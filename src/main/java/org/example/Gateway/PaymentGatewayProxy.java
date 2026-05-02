package org.example.Gateway;

import org.example.BankingSystem.IBankingSystem;
import org.example.RetryStrategy.IRetryStrategy;

public class PaymentGatewayProxy extends IPaymentGateway{
    IPaymentGateway paymentGateway;
    public PaymentGatewayProxy(IRetryStrategy retryStrategy, IBankingSystem bankingSystem, IPaymentGateway paymentGateway)
    {
        super(retryStrategy, bankingSystem);
        this.paymentGateway = paymentGateway;
    }
    @Override
    public boolean makePayment(double amount) {
        return paymentGateway.makePayment(amount);
    }
}
