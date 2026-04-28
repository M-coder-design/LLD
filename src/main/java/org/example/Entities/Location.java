package org.example.Entities;

public class Location {
    private int x;
    private int y;
    public Location(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double findDistance(int x1, int y1)
    {
        return Math.sqrt(Math.pow((x-x1),2) + Math.pow((y-y1),2));
    }
}
