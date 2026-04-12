package org.example.PaymentGateway;

import org.example.BankingSystem.RazorpayBankingSystem;

public class RazorpayPaymentGateway extends PaymentGateway{

    public RazorpayPaymentGateway()
    {
        super(new RazorpayBankingSystem());
    }
    @Override
    boolean validatePayment(double amount) {
        if(amount<10.0)
        {
            System.out.println("Transaction amount must be greater than " + 10 + " through razorpay");
            return false;
        }
        System.out.println("Validation happened successfully");
        return false;
    }

    @Override
    boolean inititatePayment(double amount, String sender, String receiver) {
        System.out.println("Initiating the payment through razorpay...");
        return bankingSystem.processPayment(amount, sender,receiver);
    }
}
