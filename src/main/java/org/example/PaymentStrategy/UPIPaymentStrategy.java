package org.example.PaymentStrategy;

public class UPIPaymentStrategy implements IPaymentStrategy{
    private String phoneNumber;
    public UPIPaymentStrategy(String phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }
    @Override
    public void makePayment(double amount) {
        System.out.println("Making payment through UPI : " + phoneNumber + " amount : " + amount);
    }
}
