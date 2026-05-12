package org.example.Decorators;

import org.example.Entities.MenuItem;
import org.example.Entities.Restaurant;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PriceRestaurantDecorator extends abstractRestaurantDecorator{
    public PriceRestaurantDecorator(IRestaurantFilter iRestaurantFilter)
    {
        super(iRestaurantFilter);
    }
    @Override
    public Map<Restaurant, List<MenuItem>> filterRestaurantMenu(String name) {
        Map<Restaurant,List<MenuItem>> restaurantList = restaurantFilter.filterRestaurantMenu(name);
        return restaurantList.entrySet().stream()
                        .sorted(Comparator.comparingDouble(entry ->
                                entry.getValue().stream()
                                        .mapToDouble(MenuItem::getPrice)
                                        .min()
                                        .orElse(Double.MAX_VALUE)))
                        .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (e1,e2) -> e1,
                LinkedHashMap::new
        ));

    }
}
