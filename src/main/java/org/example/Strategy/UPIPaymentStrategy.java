package org.example.Strategy;

public class UPIPaymentStrategy implements IPaymentStrategy{
    private String phone;
    public UPIPaymentStrategy(String phone)
    {
        this.phone = phone;
    }
    @Override
    public void makePayment(double amount) {
        System.out.println("Making payment through UPI: " + phone + " an amount of " + amount);
    }
}
