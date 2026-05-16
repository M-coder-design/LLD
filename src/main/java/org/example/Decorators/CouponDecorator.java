package org.example.Decorators;

abstract public class CouponDecorator implements IDiscount {
    protected IDiscount discount;
    public CouponDecorator(IDiscount discount)
    {
        this.discount = discount;
    }
}
