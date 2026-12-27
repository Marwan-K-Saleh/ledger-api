package com.marwan.ledger.service;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.marwan.ledger.dto.EntryResponse;
import com.marwan.ledger.model.Account;
import com.marwan.ledger.model.EntryType;
import com.marwan.ledger.model.LedgerEntry;
import com.marwan.ledger.repository.AccountRepository;
import com.marwan.ledger.repository.LedgerEntryRepository;


@Service
public class AccountService {
	private final AccountRepository accountRepository;
	private final LedgerEntryRepository ledgerEntryRepository; 
	public AccountService(AccountRepository accountRepository, LedgerEntryRepository ledgerEntryRepository) {
		this.accountRepository = accountRepository;
		 this.ledgerEntryRepository = ledgerEntryRepository;
}
    public Account createAccount(String ownerName, String currency) {
        Account account = new Account(ownerName.trim(), currency.toUpperCase());
        return accountRepository.save(account);
    }
    
    public Account getAccount(UUID id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account " + id + " not found"));
    }
    public List<Account> findAccounts(String owner, String currency) {
        if (owner != null) {
            return accountRepository.findByOwnerName(owner);
        }
        if (currency != null) {
            return accountRepository.findByCurrency(currency.toUpperCase());
        }
        return accountRepository.findAll();
    }
    @Transactional
    public Account deposit(UUID accountId, long amount) {
        Account account = getAccount(accountId);
        account.deposit(amount);
        ledgerEntryRepository.save(new LedgerEntry(account, amount, EntryType.DEPOSIT));
        return account;
    }

    public List<EntryResponse> getEntries(UUID accountId) {
        getAccount(accountId);
        return ledgerEntryRepository.findByAccountIdOrderByCreatedAtAsc(accountId)
                .stream()
                .map(EntryResponse::from)
                .toList();
    }
}
