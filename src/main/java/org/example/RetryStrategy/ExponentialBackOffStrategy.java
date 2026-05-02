package org.example.RetryStrategy;

import org.example.Gateway.IPaymentGateway;

public class ExponentialBackOffStrategy extends IRetryStrategy{
    public ExponentialBackOffStrategy(int attempt)
    {
        super(attempt);
    }
    @Override
    public boolean retryPayment(IPaymentGateway paymentGateway, double amount) {
        int index = 0;
        try {
            while(index<attempt)
            {
                System.out.println("Retrying " + index + " attempt");
                boolean result = paymentGateway.makePayment(amount);
                if(result)
                {
                    System.out.println("Successfully completed the payment after " + index + " attempts");
                    return true;
                }
                int time = (int)(1 * Math.pow(2,index));
                System.out.println("waiting for " + time + " seconds before next retry");
                Thread.sleep(time * 1000);
                index++;
            }
        } catch (InterruptedException e)
        {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("Couldn't complete the payment after " + index + " linear retries");
        return false;
    }
}
