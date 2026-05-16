package org.example;

import org.example.Entities.Cart;
import org.example.Entities.Product;
import org.example.Enums.Banks;
import org.example.Enums.CouponTypes;
import org.example.Services.IDiscountService;
import org.example.Services.InvokeDiscountService;

public class Main {
    public static Cart createCartWithItems()
    {
        Cart cart = new Cart();

        // Create 6 products with price > 600
        Product p1 = new Product("Laptop Bag", 650.0, true);
        Product p2 = new Product("Wireless Headphones", 1200.0, false);
        Product p3 = new Product("Smartwatch", 999.0, true);
        Product p4 = new Product("Gaming Mouse", 750.0, true);
        Product p5 = new Product("External SSD", 1300.0, false);
        Product p6 = new Product("Mechanical Keyboard", 800.0, true);

        // Add products to cart with quantities between 1–5
        cart.addCartItem(p1, 2);
        cart.addCartItem(p2, 1);
        cart.addCartItem(p3, 5);
        cart.addCartItem(p4, 3);
        cart.addCartItem(p5, 4);
        cart.addCartItem(p6, 2);

        return cart;
    }
    public static void main(String[] args) {
        Cart cart = createCartWithItems();
        IDiscountService discountService = new InvokeDiscountService();
        discountService.applyDiscount(cart,true, Banks.ICICI,new CouponTypes[]{CouponTypes.Seasonal, CouponTypes.Loyalty});
    }
}