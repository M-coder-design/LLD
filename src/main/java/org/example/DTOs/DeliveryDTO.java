package org.example.DTOs;

import org.example.Entities.DeliveryPartner;
import org.example.Entities.MenuItem;
import org.example.Entities.Restaurant;

import java.util.List;
import java.util.Map;

public class DeliveryDTO {
    private DeliveryPartner deliveryPartner;
    private Map<Restaurant, List<MenuItem>> menuitems;

    public DeliveryDTO(DeliveryPartner deliveryPartner, Map<Restaurant, List<MenuItem>> menuitems) {
        this.deliveryPartner = deliveryPartner;
        this.menuitems = menuitems;
    }

    public DeliveryPartner getDeliveryPartner() {
        return deliveryPartner;
    }

    public void setDeliveryPartner(DeliveryPartner deliveryPartner) {
        this.deliveryPartner = deliveryPartner;
    }

    public Map<Restaurant, List<MenuItem>> getMenuitems() {
        return menuitems;
    }

    public void setMenuitems(Map<Restaurant, List<MenuItem>> menuitems) {
        this.menuitems = menuitems;
    }
}
