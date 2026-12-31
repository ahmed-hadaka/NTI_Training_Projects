package org.hadaka.bankmanagementapi.service;

import org.hadaka.bankmanagementapi.domain.BankUser;
import org.hadaka.bankmanagementapi.domain.Role;
import org.hadaka.bankmanagementapi.dto.BankUserResponse;
import org.hadaka.bankmanagementapi.dto.CreateBankUserRequest;
import org.hadaka.bankmanagementapi.dto.LoginBankUserReq;
import org.hadaka.bankmanagementapi.dto.LoginResponse;
import org.hadaka.bankmanagementapi.repository.BankUserRepository;
import org.hadaka.bankmanagementapi.security.JWTService;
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
    private final JWTService jwtService;

    public AuthService(
            BankUserService bankUserService,
            BankUserRepository bankUserRepository,
            AuthenticationManager authenticationManager, JWTService jwtService) {
        this.bankUserService = bankUserService;
        this.bankUserRepository = bankUserRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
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


    public LoginResponse login(LoginBankUserReq request) {

        Authentication authenticated = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        String token = jwtService.generateToken(authenticated);

        BankUser user = bankUserRepository.findByUsername(authenticated.getName())
                .orElseThrow(() -> new BadCredentialsException("User not found"));

        return new LoginResponse(token, BankUserResponse.from(user));
    }
}
