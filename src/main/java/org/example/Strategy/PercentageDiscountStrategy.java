package org.example.Strategy;

public class PercentageDiscountStrategy implements IDiscountStrategy{
    private double percentage;
    public PercentageDiscountStrategy(double percentage)
    {
        this.percentage = percentage;
    }
    @Override
    public double applyDiscount(double amount) {
        System.out.println("Applying a percentage of " + percentage + " on amount " + amount);
        return amount - (percentage * amount)/100;
    }
}
