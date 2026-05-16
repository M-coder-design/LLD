package org.example.Decorators;

import org.example.Strategy.IDiscountStrategy;
import org.example.Strategy.PercentageDiscountStrategy;

public class NormalDiscount implements IDiscount{
    private IDiscountStrategy discountStrategy;
    public NormalDiscount(double percentage)
    {
        this.discountStrategy = new PercentageDiscountStrategy(percentage);
    }
    @Override
    public double applyCouponDiscount(double amount) {
        return discountStrategy.applyDiscount(amount);
    }
}
