package org.example.PaymentGateway;

import org.example.BankingSystem.IBankingSystem;

public abstract class PaymentGateway {
    IBankingSystem bankingSystem;
    public PaymentGateway(IBankingSystem bankingSystem)
    {
        this.bankingSystem = bankingSystem;
    }
    abstract boolean validatePayment(double amount);
    abstract boolean inititatePayment(double amount, String sender, String receiver);

    public boolean processPayment(double amount, String sender, String receiver)
    {
        boolean success = false;
        success = validatePayment(amount);
        if(!success)
            return false;
        success = inititatePayment(amount, sender, receiver);
        return success;
    }
}
