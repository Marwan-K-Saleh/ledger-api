package com.marwan.ledger.dto;
import java.time.Instant;
import java.util.UUID;
import com.marwan.ledger.model.EntryType;
import com.marwan.ledger.model.LedgerEntry;
public record EntryResponse(UUID id, long amount, EntryType type, Instant createdAt) {
    public static EntryResponse from(LedgerEntry entry) {
        return new EntryResponse(entry.getId(), entry.getAmount(), entry.getType(), entry.getCreatedAt());
    }
}