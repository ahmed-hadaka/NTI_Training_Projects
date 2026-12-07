package org.hadaka.service;

import org.hadaka.customAnnotation.Cachable;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Primary
public class AccountServiceImp implements AccountServiceInterface {
    private static double balance = 500000.0;

    @Override
    @Cachable
    public void withdrew(double amount) {
       balance = balance - amount;
       IO.println("Your current balance is :"+balance);
    }

    @Override
    public void deposit(double amount) {
        balance = balance + amount;
        IO.println("Your current balance is :"+balance);
        this.withdrew(amount); // will not call the cachable aspect here,
        // cuz we're calling the object withdrew method not the proxy withdrew method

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
