package org.example.payment;

public class Wallet extends PaymentMethod{

    public Wallet(String number, double balance, PaymentType paymentType){
        super(number, balance, paymentType);
    }
}
