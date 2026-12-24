package com.marwan.ledger.service;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.marwan.ledger.model.Account;
import com.marwan.ledger.repository.AccountRepository;

@Service
public class AccountService {
	private final AccountRepository accountRepository;
	public AccountService(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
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
}
