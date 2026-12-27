package com.marwan.ledger.repository;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.marwan.ledger.model.LedgerEntry;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, UUID>{
	List<LedgerEntry> findByAccountIdOrderByCreatedAtAsc(UUID accountId);
}
