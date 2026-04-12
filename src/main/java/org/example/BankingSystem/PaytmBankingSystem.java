package org.example.BankingSystem;

public class PaytmBankingSystem implements IBankingSystem{
    @Override
    public boolean processPayment(double amount, String sender, String receiver) {
        System.out.println("Processing payment of " + amount + " from " + sender + " to " + receiver + " through Paytm");
        System.out.println("Successfully processed the payment through paytm..");
        return true;
    }
}
