package org.example.RetryStrategy;

import org.example.Gateway.IPaymentGateway;

public class LinearRetryStrategy extends IRetryStrategy{
    public LinearRetryStrategy(int attempt)
    {
        super(attempt);
    }
    @Override
    public boolean retryPayment(IPaymentGateway paymentGateway, double amount) {
        int index = 0;
        while(index<attempt)
        {
            System.out.println("Retrying " + index + " attempt");
            boolean result = paymentGateway.makePayment(amount);
            if(result)
            {
                System.out.println("Successfully completed the payment after " + index + " attempts");
                return true;
            }
            index++;
        }
        System.out.println("Couldn't complete the payment after " + index + " linear retries");
        return false;
    }
}
