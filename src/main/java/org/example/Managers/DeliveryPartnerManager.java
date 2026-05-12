package org.example.Managers;

import org.example.Entities.DeliveryPartner;
import org.example.Entities.Location;
import org.example.Entities.Restaurant;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class DeliveryPartnerManager {
    private Map<DeliveryPartner, Boolean> deliveryPartnerAvailability;
    private DeliveryPartnerManager()
    {
        deliveryPartnerAvailability = new ConcurrentHashMap<>();
    }
    private static class HOLDER
    {
        private static final DeliveryPartnerManager instance = new DeliveryPartnerManager();
    }
    public static DeliveryPartnerManager getInstance()
    {
        return HOLDER.instance;
    }
    public boolean isPresent(DeliveryPartner deliveryPartner)
    {
        return deliveryPartnerAvailability.entrySet().stream().anyMatch(res-> Objects.equals(deliveryPartner,res.getKey()));
    }
    public boolean isAvailable(DeliveryPartner deliveryPartner)
    {
        if(!isPresent(deliveryPartner))
        {
            System.out.println(deliveryPartner.getName() + " is not present");
            return false;
        }
        return deliveryPartnerAvailability.get(deliveryPartner);
    }
    public DeliveryPartner assignDeliveryPartner(Location location)
    {
        List<DeliveryPartner> deliveryPartnerList = deliveryPartnerAvailability.entrySet().stream()
                .filter(Map.Entry::getValue).map(Map.Entry::getKey).toList();
        deliveryPartnerList = deliveryPartnerList.stream().sorted(
                Comparator.comparing(partner->partner.getDistance(location.getX(), location.getY()))
        ).toList();
        if(deliveryPartnerList.isEmpty())
        {
            System.out.println("No delivery partner present at the moment");
            return null;
        }
        deliveryPartnerAvailability.put(deliveryPartnerList.get(0), false);
        System.out.println("Assigning delivery partner " + deliveryPartnerList.get(0).getName());
        return deliveryPartnerList.get(0);
    }
    public void revokeDeliveryPartner(DeliveryPartner deliveryPartner)
    {
        if(!isPresent(deliveryPartner))
        {
            System.out.println(deliveryPartner.getName() + " is not registered");
            return;
        }
        System.out.println("Delivery partner " + deliveryPartner.getName() + " returned back");
        deliveryPartnerAvailability.put(deliveryPartner, true);
    }
    public int possibleNoOfOrders()
    {
        return (int) deliveryPartnerAvailability.entrySet().stream().filter(Map.Entry::getValue).count();
    }
}
