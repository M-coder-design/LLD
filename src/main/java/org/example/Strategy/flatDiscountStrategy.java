package org.example.Strategy;

public class flatDiscountStrategy implements IDiscountStrategy{
    private double flatAmount;
    public flatDiscountStrategy(double flatAmount)
    {
        this.flatAmount = flatAmount;
    }
    @Override
    public double applyDiscount(double amount) {
        if(this.flatAmount>amount)
        {
            System.out.println("Discount of " + this.flatAmount + " is not possible, hence returning the original amount");
            return amount;
        }
        System.out.println("Applying flat discount of " + flatAmount + " on " + amount);
        return amount - flatAmount;
    }
}
