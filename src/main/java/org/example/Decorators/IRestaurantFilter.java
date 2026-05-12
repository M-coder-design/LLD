package org.example.Decorators;

import org.example.Entities.MenuItem;
import org.example.Entities.Restaurant;

import java.util.List;
import java.util.Map;

public interface IRestaurantFilter {
    Map<Restaurant, List<MenuItem>> filterRestaurantMenu(String name);
}
