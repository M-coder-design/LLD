package org.example.Entities;

import org.example.Utilities.MapUtils;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;

public class CartItem {
    ConcurrentMap<MenuItem, Integer> cartItems;
    public CartItem()
    {
        cartItems = new ConcurrentHashMap<>();
    }
    public List<MenuItem> getCartItems()
    {
        return cartItems.keySet().stream().toList();
    }
    public double totalPrice()
    {
        double totalPrice= 0.0;
        for(Map.Entry<MenuItem, Integer> entry: cartItems.entrySet())
        {
            totalPrice = totalPrice + entry.getValue() * entry.getKey().getPrice();
        }
        return totalPrice;
    }
    public void addCartItem(MenuItem item, int quantity)
    {
        if(MapUtils.isEntityPresentInKeys(cartItems, item, "name"))
        {
            cartItems.entrySet().stream()
                    .filter(it->it.getKey().getName().equalsIgnoreCase(item.getName()))
                    .findFirst()
                    .ifPresent(e->e.setValue(e.getValue() + quantity));
            System.out.println("Update the value of " + item.getName());
            return;
        }
        cartItems.put(item, quantity);
        System.out.println("Adding " + item.getName() + " in the cart");
    }
}
