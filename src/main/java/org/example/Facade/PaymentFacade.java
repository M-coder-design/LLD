package org.example.Facade;

import org.example.Enums.GatewayType;
import org.example.Enums.PaymentType;
import org.example.Enums.RetryStrategy;
import org.example.Factory.GatewayFactory;
import org.example.Factory.RetryFactory;
import org.example.Gateway.IPaymentGateway;
import org.example.RetryStrategy.IRetryStrategy;

import java.io.IOException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class PaymentFacade {
    private GatewayFactory gatewayFactory;
    private RetryFactory retryFactory;
    public PaymentFacade()
    {
        gatewayFactory = GatewayFactory.getInstance();
        retryFactory = RetryFactory.getInstance();
    }
    public void recurringTask(IPaymentGateway paymentGateway, double amount)
    {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        Runnable task = () -> paymentGateway.makePayment(amount);

        scheduler.scheduleAtFixedRate(task, 0,2, TimeUnit.SECONDS);
    }
    public void startPayment(double amount, GatewayType gatewayType, RetryStrategy retryStrategy, PaymentType paymentType) throws IOException {
        IRetryStrategy retry = retryFactory.createRetryStrategy(retryStrategy,2);
        IPaymentGateway paymentGateway = gatewayFactory.createPaymentGateway(gatewayType,retry);
        switch (paymentType)
        {
            case ONE_TIME -> paymentGateway.makePayment(amount);
            default -> recurringTask(paymentGateway, amount);
        }
    }
}
