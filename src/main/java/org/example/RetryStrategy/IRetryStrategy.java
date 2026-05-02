package org.example.RetryStrategy;

import org.example.Gateway.IPaymentGateway;

abstract public class IRetryStrategy {
    int attempt;
    public IRetryStrategy(int attempt)
    {
        this.attempt = attempt;
    }
    public abstract boolean retryPayment(IPaymentGateway paymentGateway, double amount);
}
