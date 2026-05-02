package org.example.Managers;

import org.example.Entities.Restaurant;
import org.example.RequestModels.IFilterDTO;
import org.example.RequestModels.RestaurentFilterDTO;
import org.example.Store.DBStore;
import org.example.Store.IDBStore;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class RestaurantManager {
    IDBStore dbStore;
    private RestaurantManager()
    {
        dbStore = DBStore.getInstance();
    }
    private static class Holder{
        private static final RestaurantManager restaurantManager = new RestaurantManager();
    }
    public static RestaurantManager getInstance()
    {
        return Holder.restaurantManager;
    }
    public List<Restaurant> filterRestaurants(RestaurentFilterDTO filterDTO)
    {
        List<Restaurant> restaurants = getInstance().dbStore.getRestaurants().stream().filter(restaurant->{
            if(!Objects.isNull(filterDTO.getName()) && !filterDTO.getName().isEmpty())
            {
                if(!filterDTO.getName().equalsIgnoreCase(restaurant.getName()))
                {
                    return false;
                }
            }

            if (filterDTO.getPhone() != null && !filterDTO.getPhone().isEmpty()) {
                if (!restaurant.getPhone().equals(filterDTO.getPhone())) {
                    return false;
                }
            }

            // Ratings filter
            if (filterDTO.getRatings() > 0) { // apply only if ratings > 0
                if (restaurant.getRatings() < filterDTO.getRatings()) {
                    return false;
                }
            }
            return true;
        }).toList();

        if(!Objects.isNull(filterDTO.getLocation()))
        {
            restaurants.stream().sorted(Comparator.comparing(restaurant->restaurant.getLocation().
                            getDistance(filterDTO.getLocation().getX(), filterDTO.getLocation().getY())))
                    .collect(Collectors.toList());
        }
        return restaurants;
    }
}
