package org.example.Strategy;

import org.example.DTOs.DeliveryDTO;
import org.example.Entities.Customer;
import org.example.Entities.DeliveryPartner;
import org.example.Entities.MenuItem;
import org.example.Entities.Restaurant;
import org.example.Managers.DeliveryPartnerManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class MultipleDeliveryStrategy implements IDeliveryStrategy{
    @Override
    public List<DeliveryDTO> assignDeliveryPartners(Customer customer, DeliveryPartnerManager deliveryPartnerManager) {
        List<Restaurant> restaurants = customer.getCartItem().getCartItems().keySet().stream().toList();
        List<DeliveryDTO> deliveryDTOS = new ArrayList<>();
        if(deliveryPartnerManager.possibleNoOfOrders() < restaurants.size())
        {
            System.out.println("Can't process order because required number of delivery partners are not there");
            return null;
        }
        for(Restaurant restaurant: restaurants)
        {
            DeliveryPartner deliveryPartner = deliveryPartnerManager.assignDeliveryPartner(restaurant.getLocation());
            Map<Restaurant, List<MenuItem>> menuItems =
                    customer.getCartItem().getCartItems().entrySet().stream()
                            .filter(entry -> entry.getKey().equals(restaurant))
                            .collect(Collectors.toMap(
                                    Map.Entry::getKey,
                                    Map.Entry::getValue
                            ));

            deliveryDTOS.add(new DeliveryDTO(deliveryPartner, menuItems));
        }
        return deliveryDTOS;
    }
}
