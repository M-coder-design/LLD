package org.example;

import org.example.Enums.GatewayType;
import org.example.Enums.PaymentType;
import org.example.Enums.RetryStrategy;
import org.example.Facade.PaymentFacade;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        PaymentFacade paymentFacade = new PaymentFacade();
        paymentFacade.startPayment(200, GatewayType.UPI, RetryStrategy.EXPONENTIAL, PaymentType.RECURRING);
    }
}