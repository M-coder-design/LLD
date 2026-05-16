package org.example.Decorators;

import org.example.Enums.Banks;
import org.example.Strategy.IDiscountStrategy;
import org.example.Strategy.PercentageDiscountStrategy;

import java.util.Arrays;
import java.util.Objects;

public class BankDiscount extends CouponDecorator {
    private Banks[] allowedBanks = {Banks.ICICI};
    private Banks currentBank;
    private IDiscountStrategy discountStrategy;
    public BankDiscount(IDiscount discount, Banks bank) {
        super(discount);
        currentBank = bank;
        discountStrategy = new PercentageDiscountStrategy(5);
    }

    @Override
    public double applyCouponDiscount(double amount) {
        if(Objects.isNull(discount))
        {
            System.out.println("Cannot apply Bank coupon");
        }
        if(Arrays.stream(allowedBanks).anyMatch(bank->bank.equals(currentBank)))
        {
            System.out.println("Applying a banking discount of the bank " + currentBank.toString());
            return discountStrategy.applyDiscount(amount) + discount.applyCouponDiscount(amount);
        }
        System.out.println(currentBank.toString() + " do not have the banking discount");
        return amount;
    }
}
