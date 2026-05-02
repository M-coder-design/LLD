package org.example.BankingSystem;

public class RazorPayBankingSystem implements IBankingSystem{
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing a payment of amount : " + amount + " through razorpay banking");
        return true;
    }
}
