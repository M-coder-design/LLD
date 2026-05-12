package org.example.Entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Restaurant {
    private String name;
    private List<MenuItem> menuItemList;
    private Location location;
    public Restaurant(String name, Location location)
    {
        this.name = name;
        this.location = location;
        this.menuItemList = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public List<MenuItem> getMenuItemList() {
        return menuItemList;
    }
    public Location getLocation() {
        return location;
    }
    public boolean isPresent(String name)
    {
        return menuItemList.stream().anyMatch(menuItem -> Objects.equals(name,menuItem.getName()));
    }
    public MenuItem getMenuItem(String name)
    {
        if(!isPresent(name))
        {
            System.out.println(name + " is not present in the restaurant: " + name);
            return null;
        }
        return menuItemList.stream().filter(menuItem -> Objects.equals(name,menuItem.getName())).toList().getFirst();
    }
    public void addMenuItem(MenuItem menuItem)
    {
        if(isPresent(menuItem.getName()))
        {
            System.out.println(name + " is already present in the restaurant: " + name);
            return;
        }
        menuItemList.add(menuItem);
        System.out.println("Successfully added " + menuItem.getName() + " to restaurant: " + name);
    }
    public double getDistance(int x, int y)
    {
        return location.getDistance(x,y);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if(obj == null || getClass()!=obj.getClass())
            return false;
        Restaurant restaurant = (Restaurant) obj;
        return Objects.equals(restaurant.getName(),name);
    }
}
