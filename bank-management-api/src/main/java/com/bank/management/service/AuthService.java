package com.bank.management.service;

import com.bank.management.domain.BankUser;
import com.bank.management.domain.Role;
import com.bank.management.dto.BankUserResponse;
import com.bank.management.dto.CreateBankUserRequest;
import com.bank.management.dto.LoginBankUserReq;
import com.bank.management.repository.BankUserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AuthService {

    private final BankUserService bankUserService;
    private final BankUserRepository bankUserRepository;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            BankUserService bankUserService,
            BankUserRepository bankUserRepository,
            AuthenticationManager authenticationManager) {
        this.bankUserService = bankUserService;
        this.bankUserRepository = bankUserRepository;
        this.authenticationManager = authenticationManager;
    }


    @Transactional
    public BankUserResponse register(CreateBankUserRequest request) {
        CreateBankUserRequest customerRequest = new CreateBankUserRequest(
                request.username(),
                request.password(),
                request.apiKey(),
                Role.CUSTOMER
        );
        return bankUserService.createUser(customerRequest);
    }


    public BankUserResponse login(LoginBankUserReq request) {
        Authentication authRequest;

        if (request.apiKey() != null && !request.apiKey().isBlank()) {
            authRequest = new PreAuthenticatedAuthenticationToken(null, request.apiKey().trim());

        } else if (request.username() != null && !request.username().isBlank()
                && request.password() != null && !request.password().isBlank()) {
            authRequest = UsernamePasswordAuthenticationToken.unauthenticated(
                    request.username().trim(),
                    request.password()
            );

        } else {
            throw new BadCredentialsException("Provide either apiKey or both username and password");
        }

        Authentication authenticated = authenticationManager.authenticate(authRequest);

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authenticated);
        SecurityContextHolder.setContext(context);

        BankUser user = bankUserRepository.findByUsername(authenticated.getName())
                .orElseThrow(() -> new BadCredentialsException("User not found"));

        return BankUserResponse.from(user);
    }
}
