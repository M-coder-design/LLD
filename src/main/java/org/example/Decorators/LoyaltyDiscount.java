package org.example.Decorators;

import org.example.Entities.Cart;
import org.example.Entities.CartItem;
import org.example.Strategy.IDiscountStrategy;
import org.example.Strategy.PercentageDiscountStrategy;

public class LoyaltyDiscount extends CouponDecorator{
    private Cart cart;
    private IDiscountStrategy discountStrategy;
    public LoyaltyDiscount(double loyaltyPercent, Cart cart)
    {
        super(null);
        this.discountStrategy = new PercentageDiscountStrategy(loyaltyPercent);
        this.cart = cart;
    }
    @Override
    public double applyCouponDiscount(double amount) {
        if(cart.TotalPrice() > amount)
        {
            System.out.println("Loyalty discount cannot be applied over other discounts");
            return amount;
        }
        System.out.println("Applying loyalty discount on amount " + amount);
        return discountStrategy.applyDiscount(amount);
    }
}
