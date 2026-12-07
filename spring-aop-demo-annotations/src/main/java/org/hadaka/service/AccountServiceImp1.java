package org.hadaka.service;

import org.hadaka.customAnnotation.Cachable;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImp1 implements AccountServiceInterface {
    private double balance = 500000.0;

    @Override
    public void withdrew(double amount) {
       balance = balance - amount;
       IO.println("Your current balance is :"+balance);
    }

    @Override
    public void deposit(double amount) {
        balance = balance + amount;
        IO.println("Your current balance is :"+balance);
    }

    @Override
    public RuntimeException throwableMethod(){
        IO.println("In throwable method: ");
        return new RuntimeException();
    }

    @Override
    @Cachable
    public String getAccountById(int id){
        return "Account from DB";
    }
}
