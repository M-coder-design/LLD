package org.example.Managers;

import org.example.Entities.DeliveryPartners;
import org.example.Entities.Location;
import org.example.Store.DBStore;
import org.example.Store.IDBStore;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class DeliveryPartnerManager {
    private IDBStore dbStore;
    private ConcurrentMap<DeliveryPartners, Boolean> deliveryPartnersAvailability;
    private DeliveryPartnerManager()
    {
        dbStore = DBStore.getInstance();
        deliveryPartnersAvailability = new ConcurrentHashMap<>();
    }
    private static class Holder{
        private static DeliveryPartnerManager instance = new DeliveryPartnerManager();
    }
    public static DeliveryPartnerManager getInstance()
    {
        return Holder.instance;
    }
    public DeliveryPartners findDeliveryPartner(Location location) throws IOException
    {
        List<DeliveryPartners> deliveryPartners = dbStore.getDeliveryPartners().stream()
            .sorted(Comparator.comparingDouble(partner->location.getDistance(partner.getLocation().getX(), partner.getLocation().getY())))
            .filter(DeliveryPartners::isLoggedIn)
                .filter(partner->deliveryPartnersAvailability.containsKey(partner))
                .toList();

        for(DeliveryPartners dp: deliveryPartners)
        {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.println(dp.getName() + " : Do you want to take the Order");
            String res = br.readLine();
            while(!res.equalsIgnoreCase("A") || !res.equalsIgnoreCase("R"))
            {
                System.out.println("Please enter a proper response");
                res = br.readLine();
            }
            switch(res)
            {
                case "A":
                    deliveryPartnersAvailability.put(dp,true);
                    return dp;
                case "R":
                    continue;
                default:
                    break;
            }
        }
        System.out.println("No delivery partners available");
        return null;
    }
    public void resetDeliveryPartnerAvailability(DeliveryPartners deliveryPartner)
    {
        this.deliveryPartnersAvailability.remove(deliveryPartner);
        System.out.println("Delivery Partner " + deliveryPartner.getName() + " is available");
    }
}
