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

public class SingleDeliveryStrategy implements IDeliveryStrategy{
    @Override
    public List<DeliveryDTO> assignDeliveryPartners(Customer customer, DeliveryPartnerManager deliveryPartnerManager) {
        List<Restaurant> restaurants = customer.getCartItem().getCartItems().keySet().stream().toList();
        List<DeliveryDTO> deliveryDTOS = new ArrayList<>();
        Map<Restaurant,List< MenuItem>> menuItems = customer.getCartItem().getCartItems();
        if(deliveryPartnerManager.possibleNoOfOrders() < 1)
        {
            System.out.println("Can't process order because required number of delivery partners are not there");
            return null;
        }
        DeliveryPartner deliveryPartner = deliveryPartnerManager.assignDeliveryPartner(restaurants.get(0).getLocation());
        return List.of(new DeliveryDTO(deliveryPartner, menuItems));
    }
}
