package org.hadaka.service;

public interface AccountServiceInterface {
    public abstract void withdrew(double amount);

    public abstract void deposit(double amount);

    public abstract RuntimeException throwableMethod();

    public abstract String getAccountById(int id);
}
