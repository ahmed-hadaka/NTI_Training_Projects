package org.hadaka.bankmanagementapi.controller;

import org.hadaka.bankmanagementapi.domain.AccountStatus;
import org.hadaka.bankmanagementapi.dto.AccountResponse;
import org.hadaka.bankmanagementapi.dto.AccountSummaryResponse;
import org.hadaka.bankmanagementapi.dto.CreateAccountRequest;
import org.hadaka.bankmanagementapi.service.AccountService;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

import org.hadaka.bankmanagementapi.domain.AccountStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/{version}/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping(version = "1.0+") // accessed by admin and employee
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(request));
    }

    @GetMapping(path = "/{id}", version = "1.0+") // accessed by admin,employee and current authenticated user having this account.
    public ResponseEntity<AccountResponse> getAccount(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getAccount(id));
    }


    @GetMapping(path = "/visible", version = "1.0+") // accessed by admin,employee and current auth showing his/her accounts
    public ResponseEntity<List<AccountSummaryResponse>> getVisibleAccounts() {
        return ResponseEntity.ok(accountService.getVisibleAccounts());
    }

    @GetMapping(version = "1.0+") // accessed by admin and employee
    public ResponseEntity<Page<AccountSummaryResponse>> searchAccounts(
            @RequestParam(required = false) AccountStatus status,
            @RequestParam(required = false) BigDecimal minBalance,
            @RequestParam(required = false) BigDecimal maxBalance,
            @PageableDefault(size = 10, sort = "id") Pageable pageable,
            Authentication authentication) {
        return ResponseEntity.ok(accountService.searchAccounts(status, minBalance, maxBalance, pageable, authentication));
    }

    @GetMapping(path = "/search", version = "1.0+")
    public ResponseEntity<Page<AccountSummaryResponse>> searchByOwner(
            @RequestParam String owner,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(accountService.searchByOwner(owner, pageable));
    }
}
