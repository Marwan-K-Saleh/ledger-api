package com.marwan.ledger.dto;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
public record DepositRequest(@Positive @Max(100000000) long amount) {}