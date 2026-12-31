package org.hadaka.bankmanagementapi.controller;

import org.hadaka.bankmanagementapi.dto.BankUserResponse;
import org.hadaka.bankmanagementapi.dto.CreateBankUserRequest;
import org.hadaka.bankmanagementapi.service.BankUserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/{version}/users")
public class BankUserController {

    private final BankUserService bankUserService;

    public BankUserController(BankUserService bankUserService) {
        this.bankUserService = bankUserService;
    }

    @PostMapping(version = "1.0+") // accessed by admin only
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BankUserResponse> createUser(@Valid @RequestBody CreateBankUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bankUserService.createUser(request));
    }

    @GetMapping(version = "1.0+") // accessed by admin only
    public ResponseEntity<List<BankUserResponse>> getAllUsers() {
        return ResponseEntity.ok(bankUserService.getAllUsers());
    }

    @GetMapping(path = "/{id}", version = "1.0+") // accessed by admin or id = current auth user's id
    public ResponseEntity<BankUserResponse> getSpecificUser(@PathVariable Long id) {
        return ResponseEntity.ok(bankUserService.getSpecificUser(id));
    }

    @DeleteMapping(path = "/{id}", version = "1.0+") // accessed by admin only
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        bankUserService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
