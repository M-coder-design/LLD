package org.example.PaymentGateway;

public class RazorpayRetryStrategy implements RetryStrategy{
    @Override
    public boolean applyRetryStrategy(PaymentGateway paymentGateway, double amount, String sender, String receiver) {
        int retry = 6;
        boolean success = false;
        int attempt = 1;
        while (attempt <= retry) {
            System.out.println("Trying " + retry + " time");
            success = paymentGateway.processPayment(amount, sender, receiver);
            if (success) {
                System.out.println("Succeeded in " + attempt + " attempt");
                return success;
            } else {
                System.out.println("Failed in " + attempt + " attempt");
            }
            attempt++;
        }
        System.out.println("Failed after " + retry + "attempts");
        return false;
    }
}
