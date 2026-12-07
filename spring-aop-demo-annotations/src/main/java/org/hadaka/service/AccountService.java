package org.hadaka.service;

import org.hadaka.customAnnotation.Cachable;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    private double balance = 500000.0;

    @Cachable
    public void withdrew(double amount) {
        balance = balance - amount;
        IO.println("Your current balance is :"+balance);
    }

    public void deposit(double amount) {
        balance = balance + amount;
        IO.println("Your current balance is :"+balance);
    }

    public RuntimeException throwableMethod(){
        IO.println("In throwable method: ");
        return new RuntimeException();
    }

    @Cachable
    public String getAccountById(int id){
        return "Account from DB";
    }
}
