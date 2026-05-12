package org.example.Managers;

import org.example.Entities.Restaurant;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RestaurantManager {
    private List<Restaurant> restaurantList;
    private RestaurantManager()
    {
        restaurantList = new ArrayList<>();
    }
    private static class HOLDER {
        private static final RestaurantManager INSTANCE = new RestaurantManager();
    }
    public static RestaurantManager getInstance()
    {
        return HOLDER.INSTANCE;
    }
    public boolean isPresent(Restaurant restaurant)
    {
        return restaurantList.stream().anyMatch(res-> Objects.equals(restaurant,res));
    }
    public void addRestaurant(Restaurant restaurant)
    {
        if(isPresent(restaurant))
        {
            System.out.println("Restaurant " + restaurant.getName() + " is already present");
            return;
        }
        restaurantList.add(restaurant);
        System.out.println("Successfully added Restaurant: " + restaurant.getName());
    }
    public List<Restaurant> getRestaurantList() {
        return restaurantList;
    }
}
