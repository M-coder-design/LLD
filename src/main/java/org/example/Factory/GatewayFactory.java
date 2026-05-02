package org.example.Factory;

import org.example.BankingSystem.IBankingSystem;
import org.example.BankingSystem.RazorPayBankingSystem;
import org.example.BankingSystem.UPIBankingSystem;
import org.example.Enums.GatewayType;
import org.example.Gateway.CreditCardPaymentGateway;
import org.example.Gateway.IPaymentGateway;
import org.example.Gateway.PaymentGatewayProxy;
import org.example.Gateway.UPIPaymentGateway;
import org.example.RetryStrategy.IRetryStrategy;
import org.example.UI.PaymentCredentials;

import java.io.IOException;

public class GatewayFactory {
    private GatewayFactory()
    {

    }
    private static class Holder{
        private static final GatewayFactory instance = new GatewayFactory();
    }
    public static GatewayFactory getInstance()
    {
        return Holder.instance;
    }
    public IPaymentGateway createPaymentGateway(GatewayType gatewayType, IRetryStrategy retryStrategy) throws IOException {
        IPaymentGateway paymentGateway;
        IRetryStrategy paymentRetryStrategy;
        String value = PaymentCredentials.takeUserInput(gatewayType);
        switch (gatewayType)
        {
            case GatewayType.UPI -> {
                IBankingSystem bankingSystem = new UPIBankingSystem();
                IPaymentGateway UPIPaymentGateway = new UPIPaymentGateway(retryStrategy,bankingSystem,value);
                return new PaymentGatewayProxy(retryStrategy, bankingSystem, UPIPaymentGateway);
            }
            case GatewayType.RAZORPAY -> {
                IBankingSystem bankingSystem = new RazorPayBankingSystem();
                IPaymentGateway Razorpay = new CreditCardPaymentGateway(retryStrategy,bankingSystem,value);
                return new PaymentGatewayProxy(retryStrategy, bankingSystem, Razorpay);
            }
            default ->{
                return null;
            }
        }
    }
}
