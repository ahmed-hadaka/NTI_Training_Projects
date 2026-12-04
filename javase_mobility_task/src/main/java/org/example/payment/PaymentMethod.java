package org.example.payment;

public class PaymentMethod {

    private String number;
   private double balance;
   private PaymentType paymentType;

    public PaymentMethod(String number, double balance, PaymentType paymentType){
        this.number = number;
        this.balance = balance;
        this.paymentType = paymentType;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public PaymentType getCreditType() {
        return paymentType;
    }

    public void setCreditType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public void pay(double value) {
        if(isBalanceAboveLimit(value))
            balance -= balance - value;
        else{
            throw new RuntimeException("No enough balance");
        }
    }

    private boolean isBalanceAboveLimit(double value){
        if(balance - value > 0)
            return true;
        return  false;
    }
}
