package org.hadaka;

public interface AccountServiceInterface {
    public abstract void withdrew(double amount);

    public abstract void deposit(double amount);

    public abstract RuntimeException throwableMethod();
}
