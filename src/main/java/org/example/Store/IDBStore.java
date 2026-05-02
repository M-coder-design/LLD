package org.example.Store;

import org.example.Entities.CustomerProfile;
import org.example.Entities.DeliveryPartners;
import org.example.Entities.Restaurant;

import java.util.concurrent.CopyOnWriteArrayList;

public interface IDBStore {
    void registerCustomerProfile(CustomerProfile customerProfile);
    void registerDeliveryPartner(DeliveryPartners deliveryPartner);
    void registerRestaurant(Restaurant restaurant);
    CopyOnWriteArrayList<Restaurant> getRestaurants();
    CopyOnWriteArrayList<DeliveryPartners> getDeliveryPartners();
    CopyOnWriteArrayList<CustomerProfile> getCustomerProfiles();
}
