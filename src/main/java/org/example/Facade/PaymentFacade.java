package org.example.Facade;

import org.example.PaymentGateway.Factory.PaymentGatewayFactory;
import org.example.PaymentGateway.PaymentGateway;

public class PaymentFacade {
    PaymentGatewayFactory gatewayFactory;
    public PaymentFacade()
    {
        gatewayFactory = new PaymentGatewayFactory();
    }
    public boolean makePayment(PaymentRequest paymentRequest)
    {
        PaymentGateway gateway = gatewayFactory.createGateway(paymentRequest.vendor);
        return gateway.processPayment(paymentRequest.amount, paymentRequest.sender, paymentRequest.receiver);
    }
}
