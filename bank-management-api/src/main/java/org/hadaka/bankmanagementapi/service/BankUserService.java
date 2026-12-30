package org.hadaka.bankmanagementapi.service;

import org.hadaka.bankmanagementapi.domain.BankUser;
import org.hadaka.bankmanagementapi.dto.BankUserResponse;
import org.hadaka.bankmanagementapi.dto.CreateBankUserRequest;
import org.hadaka.bankmanagementapi.exception.ResourceNotFoundException;
import org.hadaka.bankmanagementapi.repository.BankUserRepository;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BankUserService {

    private final BankUserRepository bankUserRepository;
    private final PasswordEncoder passwordEncoder;

    public BankUserService(
            BankUserRepository bankUserRepository,
            PasswordEncoder passwordEncoder) {
        this.bankUserRepository = bankUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public BankUserResponse createUser(CreateBankUserRequest request) {
        String username = request.username().trim();
        if (bankUserRepository.findByUsername(username).isPresent()) {
            throw new DataIntegrityViolationException("Username already exists: " + username);
        }
        String apiKey = (request.apiKey() == null || request.apiKey().isBlank())
                ? null
                : request.apiKey().trim();

        BankUser user = new BankUser(
                username,
                passwordEncoder.encode(request.password()),
                apiKey,
                request.role()
        );
        return BankUserResponse.from(bankUserRepository.save(user));
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<BankUserResponse> getAllUsers() {
        return bankUserRepository.findAll().stream()
                .map(BankUserResponse::from)
                .toList();
    }

    @PreAuthorize("hasRole('ADMIN') or @bankUserService.isSameUser(#id, authentication.name)")
    public BankUserResponse getSpecificUser(Long id) {
        BankUser user = bankUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return BankUserResponse.from(user);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(Long id) {
        if (!bankUserRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        bankUserRepository.deleteById(id);
    }

    public boolean isSameUser(Long id, String currentUsername) {
        if (id == null || currentUsername == null) {
            return false;
        }
        return bankUserRepository.findById(id)
                .map(user -> user.getUsername().equals(currentUsername))
                .orElse(false);
    }
}
