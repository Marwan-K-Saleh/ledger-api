package com.marwan.ledger.model;
import java.time.Instant;
import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name = "ledger_entries")
public class LedgerEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;
    @Column(nullable = false)
    private long amount;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EntryType type;
    @Column(nullable = false)
    private Instant createdAt;
    protected LedgerEntry(){}
    public LedgerEntry(Account account, long amount, EntryType type) {
        this.account = account;
        this.amount = amount;
        this.type = type;
        this.createdAt = Instant.now();
    }
    public UUID getId(){return id;}
    public Account getAccount(){return account;}
    public long getAmount(){return amount;}
    public EntryType getType(){return type;}
    public Instant getCreatedAt(){return createdAt;}
}
