package org.example.Gateway;

import org.example.BankingSystem.IBankingSystem;
import org.example.RetryStrategy.IRetryStrategy;

public class CreditCardPaymentGateway extends IPaymentGateway {
    private String creditCard;
    public CreditCardPaymentGateway(IRetryStrategy retryStrategy, IBankingSystem bankingSystem, String creditCard)
    {
        super(retryStrategy, bankingSystem);
        this.creditCard = creditCard;
    }
    @Override
    public boolean makePayment(double amount) {
        System.out.println("Processing payment through credit card " + creditCard);
        boolean result = bankingSystem.processPayment(amount);
        if(result)
        {
            System.out.println("Payment completed successfully through UPI");
            return result;
        }
        return retryStrategy.retryPayment(this, amount);
    }
}
