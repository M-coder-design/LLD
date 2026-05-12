package org.example.Entities;

import java.util.Objects;

public class DeliveryPartner {
    private String name;
    private Location location;

    public DeliveryPartner(String name, Location location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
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
        DeliveryPartner restaurant = (DeliveryPartner) obj;
        return Objects.equals(restaurant.getName(),name);
    }
}
