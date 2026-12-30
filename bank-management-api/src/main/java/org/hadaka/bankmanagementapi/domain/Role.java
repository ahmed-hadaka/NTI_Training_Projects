package org.hadaka.bankmanagementapi.domain;

public enum Role {
    ADMIN,
    EMPLOYEE,
    CUSTOMER;

    public String asAuthority() {
        return "ROLE_" + name();
    }
}
