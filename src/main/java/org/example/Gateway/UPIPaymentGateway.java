package org.example.Gateway;

import org.example.BankingSystem.IBankingSystem;
import org.example.BankingSystem.UPIBankingSystem;
import org.example.RetryStrategy.IRetryStrategy;

public class UPIPaymentGateway extends IPaymentGateway{
    private String phone;
    public UPIPaymentGateway(IRetryStrategy retryStrategy, IBankingSystem bankingSystem, String phone)
    {
        super(retryStrategy, bankingSystem);
        this.phone = phone;
    }
    @Override
    public boolean makePayment(double amount) {
        System.out.println("Processing payment through phone " + phone);
        boolean result = bankingSystem.processPayment(amount);
        if(result)
        {
            System.out.println("Payment completed successfully through UPI");
            return result;
        }
        return retryStrategy.retryPayment(this, amount);
    }
}
