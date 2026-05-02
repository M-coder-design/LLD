package org.example.Entities;

public class DeliveryPartners {
    private String name;
    private long phone;
    private Location location;
    private boolean isLoggedIn;

    public DeliveryPartners(String name, long phone, Location location) {
        this.name = name;
        this.phone = phone;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public long getPhone() {
        return phone;
    }

    public Location getLocation() {
        return location;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }
    public void setLoggedIn(boolean isLoggedIn)
    {
        this.isLoggedIn = isLoggedIn;
    }
}
