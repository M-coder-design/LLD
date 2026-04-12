package org.example.PaymentGateway;

public interface RetryStrategy {
    boolean applyRetryStrategy(PaymentGateway gateway, double amount, String sender, String receiver);
}
