package org.example.Entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Restaurant {
    private List<MenuItem> menuItems;
    private String name;
    private String phone;
    private Location location;
    private boolean isLogin;
    private double ratings;

    public Restaurant(String name, String phone, Location location, boolean isLogin, double ratings) {
        this.menuItems = new ArrayList<>();
        this.name = name;
        this.phone = phone;
        this.location = location;
        this.isLogin = isLogin;
        this.ratings = ratings;
    }
    public boolean isPresent(MenuItem menuItem)
    {
        return menuItems.stream().anyMatch(menu-> Objects.equals(menuItem.getName(),menu.getName()));
    }
    public void addMenuItem(MenuItem menuItem)
    {
        if(isPresent(menuItem))
        {
            System.out.println(menuItem.getName() + " is already present in the restaurant's menu");
            return;
        }
        menuItems.add(menuItem);
        System.out.println("Successfully added menuitem: " + menuItem.getName() + " to the list");
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public Location getLocation() {
        return location;
    }

    public boolean isLogin() {
        return isLogin;
    }

    public double getRatings() {
        return ratings;
    }
    public void setRatings(double ratings)
    {
        this.ratings = ratings;
    }
}
