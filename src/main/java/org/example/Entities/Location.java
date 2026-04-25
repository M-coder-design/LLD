package org.example.Entities;

public class Location {
    int x;
    int y;
    public void setLocation(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    public double findDistance(int x1, int y1)
    {
        return Math.sqrt(Math.pow((x-x1),2) + Math.pow((y-y1),2));
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
