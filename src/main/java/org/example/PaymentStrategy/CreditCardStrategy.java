package org.example.PaymentStrategy;

public class CreditCardStrategy implements IPaymentStrategy{
    private String creditCardNumber;
    public CreditCardStrategy(String creditCardNumber)
    {
        this.creditCardNumber = creditCardNumber;
    }
    @Override
    public void makePayment(double amount) {
        System.out.println("Making payment through credit card : " + creditCardNumber + " amount : " + amount);
    }
}
