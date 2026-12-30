package com.bank.management.controller;

import com.bank.management.dto.BankUserResponse;
import com.bank.management.dto.CreateBankUserRequest;
import com.bank.management.dto.LoginBankUserReq;
import com.bank.management.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<BankUserResponse> register(
            @Valid @RequestBody CreateBankUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<BankUserResponse> login(
            @RequestBody LoginBankUserReq request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
