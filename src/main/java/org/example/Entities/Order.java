package org.example.Entities;

import org.example.Enums.PaymentType;
import org.example.PaymentStrategy.IPaymentStrategy;

public class Order {
    private IPaymentStrategy paymentStrategy;
    private PaymentType paymentType;
    private CartItem cartItem;

    public Order(IPaymentStrategy paymentStrategy, PaymentType paymentType, CartItem cartItem) {
        this.paymentStrategy = paymentStrategy;
        this.paymentType = paymentType;
        this.cartItem = cartItem;
    }

    public IPaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public CartItem getCartItem() {
        return cartItem;
    }
}
