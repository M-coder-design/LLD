package org.example.Services;

import org.example.Entities.Cart;
import org.example.Enums.Banks;
import org.example.Enums.CouponTypes;

public interface IDiscountService {
    double applyDiscount(Cart cart, boolean applyProductDiscount, Banks bank, CouponTypes[] couponTypes);
}
