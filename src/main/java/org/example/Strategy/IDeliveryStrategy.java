package org.example.Strategy;

import org.example.DTOs.DeliveryDTO;
import org.example.Entities.Customer;
import org.example.Managers.DeliveryPartnerManager;

import java.util.List;

public interface IDeliveryStrategy {
    List<DeliveryDTO> assignDeliveryPartners(Customer customer, DeliveryPartnerManager deliveryPartnerManager);
}
