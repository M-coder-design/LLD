package org.example.PaymentGateway;

import org.example.BankingSystem.IBankingSystem;

public class PaymentGatewayProxy extends PaymentGateway{
    public PaymentGateway paymentGateway;
    public RetryStrategy retryStrategy;
    public PaymentGatewayProxy(IBankingSystem bankingSystem, PaymentGateway paymentGateway, RetryStrategy retryStrategy)
    {
        super(bankingSystem);
        this.paymentGateway = paymentGateway;
        this.retryStrategy = retryStrategy;
    }
    @Override
    boolean validatePayment(double amount) {
        return paymentGateway.validatePayment(amount);
    }

    @Override
    boolean inititatePayment(double amount, String sender, String receiver) {
        return paymentGateway.inititatePayment(amount,sender,receiver);
    }

    @Override
    public boolean processPayment(double amount, String sender, String receiver)
    {
        return retryStrategy.applyRetryStrategy(paymentGateway, amount, sender, receiver);
    }
}
