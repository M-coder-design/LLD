package org.example.OrderTemplate;

import org.example.DTOs.DeliveryDTO;
import org.example.Entities.Customer;
import org.example.Entities.DeliveryPartner;
import org.example.Entities.Restaurant;
import org.example.Enums.DeliveryStrategy;
import org.example.Strategy.IDeliveryStrategy;
import org.example.Strategy.MultipleDeliveryStrategy;
import org.example.Strategy.SingleDeliveryStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class OrderExecutor extends OrderManager{
    public OrderExecutor()
    {
        super();
    }
    @Override
    public List<DeliveryDTO> takeOrder(Customer customer, DeliveryStrategy deliveryStrategy) {
        IDeliveryStrategy iDeliveryStrategy;
        switch (deliveryStrategy)
        {
            case MULTI_DELIVERY -> {
                iDeliveryStrategy = new MultipleDeliveryStrategy();
            }
            case SINGLE_DELIVERY -> {
                iDeliveryStrategy = new SingleDeliveryStrategy();
            }
            default -> {
                return new ArrayList<>();
            }
        }
        List<DeliveryDTO> deliveryDTOS = iDeliveryStrategy.assignDeliveryPartners(customer, deliveryPartnerManager);
        return deliveryDTOS;
    }

    @Override
    public void processOrder(List<DeliveryDTO> deliveries, Customer customer) {
        try (ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(deliveries.size())) {
            for (DeliveryDTO dto : deliveries) {
                DeliveryPartner partner = dto.getDeliveryPartner();

                // Sum distances for ALL restaurants in the map
                double totalDistance = dto.getMenuitems().keySet().stream()
                        .mapToDouble(r -> r.getDistance(
                                partner.getLocation().getX(),
                                partner.getLocation().getY()
                        ))
                        .sum();

                long interval = Math.round(totalDistance); // seconds

                Runnable task = () -> {
                    System.out.println("Running task for partner " + partner.getName() +
                            " with total restaurant distance = " + totalDistance +
                            " (interval: " + interval + " seconds).");
                    // put your business logic here
                };

                scheduler.scheduleAtFixedRate(task, 0, interval, TimeUnit.SECONDS);
            }
        }
    }
}
