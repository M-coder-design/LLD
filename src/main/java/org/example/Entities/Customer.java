package org.example.Entities;

public class Customer {
    private String name;
    private Location location;
    private CartItem cartItem;
    public Customer(String name, Location location)
    {
        this.name = name;
        this.location = location;
        cartItem = new CartItem();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public CartItem getCartItem() {
        return cartItem;
    }

    public void setCartItem(CartItem cartItem) {
        this.cartItem = cartItem;
    }
}
