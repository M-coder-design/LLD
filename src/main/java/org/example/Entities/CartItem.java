package org.example.Entities;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

public class CartItem {
    private Map<Restaurant, List<MenuItem>> cartItems;
    public CartItem()
    {
        cartItems = new ConcurrentHashMap<>();
    }

    public Map<Restaurant, List<MenuItem>> getCartItems() {
        return cartItems;
    }

    public void setCartItems(Map<Restaurant, List<MenuItem>> cartItems) {
        this.cartItems = cartItems;
    }
    public Map<Restaurant, Double> getPriceByRestaurant()
    {
        Map<Restaurant, Double> restaurantTotalPrice =
                cartItems.entrySet().stream()
                        .collect(Collectors.toMap(
                                Map.Entry::getKey, // restaurant
                                entry -> entry.getValue().stream()
                                        .mapToDouble(MenuItem::getPrice)
                                        .sum() // total price of menu items
                        ));
        return restaurantTotalPrice;
    }

}
