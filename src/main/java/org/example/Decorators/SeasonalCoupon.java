package org.example.Decorators;

import org.example.Strategy.IDiscountStrategy;
import org.example.Strategy.PercentageDiscountStrategy;

import java.util.Objects;

public class SeasonalCoupon extends CouponDecorator{
    private IDiscountStrategy discountStrategy;
    public SeasonalCoupon(IDiscount discount, double discountPercentage)
    {
        super(discount);
        discountStrategy = new PercentageDiscountStrategy(discountPercentage);
    }
    @Override
    public double applyCouponDiscount(double amount) {
        if(Objects.isNull(discount))
        {
            System.out.println("Cannot apply Seasonal coupon");
        }
        return discountStrategy.applyDiscount(amount) + discount.applyCouponDiscount(amount);
    }
}
