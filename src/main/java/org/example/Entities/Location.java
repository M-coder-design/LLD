package org.example.Entities;

public class Location {
    private int x;
    private int y;
    public Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double getDistance(int x, int y)
    {
        return Math.sqrt(Math.pow((this.x - x),2) + Math.pow((this.y - y),2));
    }
}
