package org.example.PaymentGateway.Factory;

import org.example.BankingSystem.PaytmBankingSystem;
import org.example.BankingSystem.RazorpayBankingSystem;
import org.example.PaymentGateway.*;

public class PaymentGatewayFactory {
    public PaymentGateway createGateway(GatewayVendor gatewayVendor)
    {
        PaymentGateway paymentGateway;
        switch (gatewayVendor)
        {
            case GatewayVendor.PAYTM:
                paymentGateway = new PaymentGatewayProxy(new PaytmBankingSystem(), new PaytmPaymentGateway(), new PaytmRetryStrategy());
                return paymentGateway;
            default:
                paymentGateway = new PaymentGatewayProxy(new RazorpayBankingSystem(), new RazorpayPaymentGateway(), new RazorpayRetryStrategy());
                return paymentGateway;
        }
    }
}
