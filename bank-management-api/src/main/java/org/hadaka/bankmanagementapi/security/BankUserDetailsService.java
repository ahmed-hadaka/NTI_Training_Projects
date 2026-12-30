package org.hadaka.bankmanagementapi.security;

import org.hadaka.bankmanagementapi.domain.BankUser;
import org.hadaka.bankmanagementapi.repository.BankUserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class BankUserDetailsService implements UserDetailsService {

    private final BankUserRepository repo;

    public BankUserDetailsService(BankUserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        BankUser u = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return User.withUsername(u.getUsername())
                .password(u.getPasswordHash())
                .authorities(u.getRole().asAuthority())
                .disabled(!u.isActive())
                .build();
    }
}
