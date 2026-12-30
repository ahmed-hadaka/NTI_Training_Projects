package com.bank.management.security;

import com.bank.management.domain.BankUser;
import com.bank.management.repository.BankUserRepository;
import java.util.List;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
public class ApiKeyAuthenticationProvider implements AuthenticationProvider {

    private final BankUserRepository bankUserRepository;

    public ApiKeyAuthenticationProvider(BankUserRepository bankUserRepository) {
        this.bankUserRepository = bankUserRepository;
    }

    @Override
    public Authentication authenticate(Authentication authentication) {
        String rawApiKey = (String) authentication.getCredentials();
        if (rawApiKey == null || rawApiKey.isBlank()) {
            throw new BadCredentialsException("API key is missing");
        }

        BankUser matchedUser = bankUserRepository.findByApiKey(rawApiKey.trim())
                .orElseThrow(() -> new BadCredentialsException("Invalid API key"));

        if (!matchedUser.isActive()) {
            throw new DisabledException("User account is disabled");
        }

        return new PreAuthenticatedAuthenticationToken(
                matchedUser.getUsername(),
                null,
                List.of(new SimpleGrantedAuthority(matchedUser.getRole().asAuthority()))
        );
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return PreAuthenticatedAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
