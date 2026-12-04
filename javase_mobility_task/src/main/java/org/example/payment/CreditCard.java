package org.example.payment;

public class CreditCard extends PaymentMethod{

    public CreditCard(String number, double balance, PaymentType paymentType){
        super(number, balance, paymentType);
    }
}
