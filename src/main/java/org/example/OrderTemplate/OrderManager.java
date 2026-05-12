package org.example.OrderTemplate;

import org.example.DTOs.DeliveryDTO;
import org.example.Entities.Customer;
import org.example.Entities.DeliveryPartner;
import org.example.Entities.Restaurant;
import org.example.Enums.DeliveryStrategy;
import org.example.Enums.PaymentType;
import org.example.Managers.DeliveryPartnerManager;

import java.util.List;
import java.util.Map;

abstract public class OrderManager {
    protected DeliveryPartnerManager deliveryPartnerManager;
    public OrderManager()
    {
        deliveryPartnerManager = DeliveryPartnerManager.getInstance();
    }
    public void manageOrders()
    {

    }
    public abstract List<DeliveryDTO> takeOrder(Customer customer, DeliveryStrategy deliveryStrategy);
    public abstract void processOrder(List<DeliveryDTO> deliveries, Customer customer);
}
