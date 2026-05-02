package org.example.Gateway;

import org.example.BankingSystem.IBankingSystem;
import org.example.RetryStrategy.IRetryStrategy;

abstract public class IPaymentGateway {
    protected IRetryStrategy retryStrategy;
    protected IBankingSystem bankingSystem;
    public IPaymentGateway(IRetryStrategy retryStrategy, IBankingSystem bankingSystem)
    {
        this.retryStrategy = retryStrategy;
        this.bankingSystem = bankingSystem;
    }
    public abstract boolean makePayment(double amount);
}
