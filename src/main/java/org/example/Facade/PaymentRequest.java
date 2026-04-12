package org.example.Facade;

import org.example.PaymentGateway.Factory.GatewayVendor;

public class PaymentRequest {
    double amount;
    String sender;
    String receiver;
    GatewayVendor vendor;

    public PaymentRequest(double amount, String sender, String receiver, GatewayVendor vendor) {
        this.amount = amount;
        this.sender = sender;
        this.receiver = receiver;
        this.vendor = vendor;
    }

}
