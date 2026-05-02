package org.example.Store;

import org.example.Entities.CustomerProfile;
import org.example.Entities.DeliveryPartners;
import org.example.Entities.Restaurant;
import org.example.Utilities.GenericChecker;

import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public class DBStore implements IDBStore{
    private CopyOnWriteArrayList<Restaurant> restaurants;
    private CopyOnWriteArrayList<DeliveryPartners> deliveryPartners;
    private CopyOnWriteArrayList<CustomerProfile> customerProfiles;
    private DBStore()
    {
        restaurants = new CopyOnWriteArrayList<>();
        deliveryPartners = new CopyOnWriteArrayList<>();
        customerProfiles = new CopyOnWriteArrayList<>();
    }
    private static class Holder
    {
        private static final DBStore instance = new DBStore();
    }
    public static DBStore getInstance()
    {
        return Holder.instance;
    }
    public void registerCustomerProfile(CustomerProfile customerProfile){
        if(GenericChecker.isEntityPresent(customerProfiles, customerProfile, "username"))
        {
            System.out.println("User is already registered with the same name: " + customerProfile.getUsername());
            return;
        }
        customerProfiles.add(customerProfile);
        System.out.println("Registered new User: " + customerProfile.getUsername());
    }
    public void registerDeliveryPartner(DeliveryPartners deliveryPartner){
        if(GenericChecker.isEntityPresent(deliveryPartners, deliveryPartner, "name"))
        {
            System.out.println("Delivery is already registered with the same name: " + deliveryPartner.getName());
            return;
        }
        deliveryPartners.add(deliveryPartner);
        System.out.println("Registered new Delivery Partner: " + deliveryPartner.getName());
    }
    public void registerRestaurant(Restaurant restaurant)
    {
        if(GenericChecker.isEntityPresent(restaurants, restaurant, "name"))
        {
            System.out.println("Restaurant is already present with the same name: " + restaurant.getName());
            return;
        }
        restaurants.add(restaurant);
        System.out.println("Registered new restaurant: " + restaurant.getName());
    }

    public CopyOnWriteArrayList<Restaurant> getRestaurants() {
        return restaurants;
    }

    public CopyOnWriteArrayList<DeliveryPartners> getDeliveryPartners() {
        return deliveryPartners;
    }

    public CopyOnWriteArrayList<CustomerProfile> getCustomerProfiles() {
        return customerProfiles;
    }
}
