package org.example.Entities;

public class CustomerProfile {
    private String username;
    private long phone;
    private Location location;
    private boolean isLoggedIn;
    public CustomerProfile(String username, long phone, Location location)
    {
        this.username = username;
        this.phone = phone;
        this.location = location;
    }

    public String getUsername() {
        return username;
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
