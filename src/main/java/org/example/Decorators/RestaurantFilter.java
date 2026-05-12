package org.example.Decorators;

import org.example.Entities.MenuItem;
import org.example.Entities.Restaurant;
import org.example.Managers.RestaurantManager;

import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class RestaurantFilter implements IRestaurantFilter{
    private RestaurantManager restaurantManager;
    public RestaurantFilter()
    {
        restaurantManager = RestaurantManager.getInstance();
    }
    @Override
    public Map<Restaurant, List<MenuItem>> filterRestaurantMenu(String name) {
        Map<Restaurant, List<MenuItem>> filterResult = new ConcurrentHashMap<>();
        List<Restaurant> restaurants = restaurantManager.getRestaurantList();
        restaurants.forEach(restaurant -> {
            if(restaurant.isPresent(name))
            {
                filterResult.put(restaurant, restaurant.getMenuItemList().stream().filter(food-> Objects.equals(food.getName(),name)).toList());
            }
        });
        return filterResult;
    }
}
