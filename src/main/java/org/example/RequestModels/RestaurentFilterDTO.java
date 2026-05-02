package org.example.RequestModels;

import org.example.Entities.Location;

public class RestaurentFilterDTO implements IFilterDTO {
    private String name;
    private String phone;
    private Location location;
    private double ratings;
    private RestaurentFilterDTO(Builder builder)
    {
        this.name = builder.name;
        this.phone = builder.phone;
        this.location = builder.location;
        this.ratings = builder.ratings;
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

    public double getRatings() {
        return ratings;
    }

    public static class Builder {
        private String name;
        private String phone;
        private Location location;
        private double ratings;

        public Builder setName(String name)
        {
            this.name = name;
            return this;
        }
        public Builder setPhone(String phone)
        {
            this.phone = phone;
            return this;
        }
        public Builder setLocation(Location location)
        {
            this.location = location;
            return this;
        }
        public Builder setRatings(double ratings)
        {
            this.ratings = ratings;
            return this;
        }
    }
}
