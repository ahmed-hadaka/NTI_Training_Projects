package org.hadaka;

public class AccountServiceImp implements AccountServiceInterface {
    private static double balance = 500000.0;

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
}
