package org.example.Decorators;

abstract public class abstractRestaurantDecorator implements IRestaurantFilter{
    protected IRestaurantFilter restaurantFilter;
    public abstractRestaurantDecorator(IRestaurantFilter restaurantFilter)
    {
        this.restaurantFilter = restaurantFilter;
    }
}
