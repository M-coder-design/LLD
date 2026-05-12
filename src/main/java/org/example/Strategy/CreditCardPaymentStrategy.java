package org.example.Strategy;

public class CreditCardPaymentStrategy implements IPaymentStrategy{
    private String creditCard;
    public CreditCardPaymentStrategy(String creditCard)
    {
        this.creditCard = creditCard;
    }
    @Override
    public void makePayment(double amount) {
        System.out.println("Making payment through CreditCard: " + creditCard + " an amount of " + amount);
    }
}
