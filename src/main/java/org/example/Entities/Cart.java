package org.example.Entities;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> cartItemList;
    public Cart()
    {
        cartItemList = new ArrayList<>();
    }
    public List<CartItem> getCartItemList() {
        return cartItemList;
    }
    public void addCartItem(Product p, int q)
    {
        cartItemList.add(new CartItem(p,q));
    }
    public double TotalPrice()
    {
        return cartItemList.stream().mapToDouble(item->item.getProduct().getPrice() * item.getQuantity()).sum();
    }
}
