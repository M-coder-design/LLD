package org.example;

import org.example.Facade.PaymentFacade;
import org.example.Facade.PaymentRequest;
import org.example.PaymentGateway.Factory.GatewayVendor;

public class Main {
    public static void main(String[] args) {
        PaymentRequest paymentRequest = new PaymentRequest(1000, "Mayukh", "Rajdeep", GatewayVendor.PAYTM);
        PaymentFacade payments = new PaymentFacade();
        payments.makePayment(paymentRequest);
    }
}