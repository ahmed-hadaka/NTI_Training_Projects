package org.hadaka.bankmanagementapi.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class BankUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String username;

    @Column(nullable = false)
    private String passwordHash;

    @Column(unique = true)
    private String apiKey;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private Role role;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "bankUser")
    private Set<Account> accounts = new HashSet<>();

    @Column(nullable = false)
    private boolean active = true;

    protected BankUser() {}

    public BankUser(String username, String passwordHash, Role role) {
        this(username, passwordHash, null, role);
    }

    public BankUser(String username, String passwordHash, String apiKey, Role role) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.apiKey = apiKey;
        this.role = role;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getApiKey() { return apiKey; }
    public Role getRole() { return role; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public void addAccount(Account account) {
        accounts.add(account);
    }
}
