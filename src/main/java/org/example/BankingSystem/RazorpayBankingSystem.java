package org.example.BankingSystem;

public class RazorpayBankingSystem implements IBankingSystem{
    @Override
    public boolean processPayment(double amount, String sender, String receiver) {
        System.out.println("Processing payment of " + amount + " from " + sender + " to " + receiver + " through razorpay");
        System.out.println("Successfully processed the payment through razorpay..");
        return true;
    }
}
