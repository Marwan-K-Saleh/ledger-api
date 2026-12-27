package com.marwan.ledger.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.marwan.ledger.dto.CreateAccountRequest;
import com.marwan.ledger.model.Account;
import com.marwan.ledger.service.AccountService;
import com.marwan.ledger.dto.DepositRequest;
import com.marwan.ledger.dto.EntryResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
public class AccountController {
  private final AccountService accountService;

  public AccountController(AccountService accountService) {
    this.accountService = accountService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Account createAccount(@Valid @RequestBody CreateAccountRequest request) {
    return accountService.createAccount(request.ownerName(), request.currency());
  }

  @GetMapping("/{id}")
  public Account getAccount(@PathVariable("id") UUID id) {
    return accountService.getAccount(id);
  }

  @GetMapping
  public List<Account> findAccounts(@RequestParam(name = "owner", required = false) String owner, @RequestParam(name = "currency", required = false) String currency) {
    return accountService.findAccounts(owner, currency);
  }
  @PostMapping("/{id}/deposits")
  public Account deposit(@PathVariable("id") UUID id, @Valid @RequestBody DepositRequest request) {
    return accountService.deposit(id, request.amount());
  }

  @GetMapping("/{id}/entries")
  public List<EntryResponse> getEntries(@PathVariable("id") UUID id) {
    return accountService.getEntries(id);
  }
}