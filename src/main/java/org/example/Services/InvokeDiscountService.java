package org.example.Services;

import org.example.Decorators.*;
import org.example.Entities.Cart;
import org.example.Entities.Product;
import org.example.Enums.Banks;
import org.example.Enums.CouponTypes;
import org.example.Strategy.PercentageDiscountStrategy;

import java.util.List;

public class InvokeDiscountService implements IDiscountService{
    private void applyProductDiscounts(Cart cart)
    {
        IDiscount productlevelDiscount = new NormalDiscount(1);
        System.out.println("Applying product level discounts....");
        cart.getCartItemList().stream().filter(cartitem->cartitem.getProduct().isDiscountApplicable())
                .forEach(
                        cartitem->cartitem.getProduct().setPrice(productlevelDiscount.applyCouponDiscount(
                                cartitem.getProduct().getPrice()
                        ))
                );
    }
    public double applyDiscount(Cart cart, boolean applyProductDiscount, Banks bank, CouponTypes[] couponTypes)
    {
        IDiscount discount = new NormalDiscount(0);
        for(CouponTypes couponType: couponTypes)
        {
            switch(couponType)
            {
                case CouponTypes.Seasonal -> discount = new SeasonalCoupon(discount, 20);
                case CouponTypes.Loyalty -> discount = new LoyaltyDiscount(20,cart);
                case CouponTypes.Normal -> discount = new NormalDiscount(3);
            }
        }
        discount = new BankDiscount(discount, bank);
        System.out.println("Applying total discount.......");
        return discount.applyCouponDiscount(cart.TotalPrice());
    }
}
