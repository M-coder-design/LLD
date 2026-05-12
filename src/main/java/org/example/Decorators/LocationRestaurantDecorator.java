package org.example.Decorators;

import org.example.Entities.Location;
import org.example.Entities.MenuItem;
import org.example.Entities.Restaurant;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LocationRestaurantDecorator extends abstractRestaurantDecorator{
    private Location location;
    public LocationRestaurantDecorator(Location location, IRestaurantFilter iRestaurantFilter)
    {
        super(iRestaurantFilter);
        this.location = location;
    }
    @Override
    public Map<Restaurant, List<MenuItem>> filterRestaurantMenu(String name) {
        Map<Restaurant,List<MenuItem>> restaurantList = restaurantFilter.filterRestaurantMenu(name);
        return restaurantList.entrySet()
                .stream().sorted(
                        Comparator.comparing(entry->entry.getKey().getDistance(location.getX(), location.getY()))
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1,e2) -> e1,
                        LinkedHashMap::new
                ));
    }
}
