package com.marwan.ledger.repository;
import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.marwan.ledger.model.Account;

public interface AccountRepository extends JpaRepository<Account,UUID>{

	List<Account> findByOwnerName(String name);
	List<Account> findByCurrency(String currency);

}
