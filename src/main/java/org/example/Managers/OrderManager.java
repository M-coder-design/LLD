package org.example.Managers;

import org.example.Entities.*;
import org.example.Enums.PaymentMode;
import org.example.Enums.PaymentType;
import org.example.PaymentStrategy.CreditCardStrategy;
import org.example.PaymentStrategy.IPaymentStrategy;
import org.example.PaymentStrategy.UPIPaymentStrategy;
import org.example.Store.DBStore;
import org.example.Store.IDBStore;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

abstract public class OrderManager {
    protected IDBStore dbStore;
    protected DeliveryPartnerManager deliveryPartnerManager;
    public OrderManager()
    {
        dbStore = DBStore.getInstance();
        deliveryPartnerManager = DeliveryPartnerManager.getInstance();
    }
    protected abstract Order createOrder(IPaymentStrategy paymentStrategy, PaymentType paymentType, CartItem item);
    protected abstract DeliveryPartners findDeliveryPartner(Location location);
    protected abstract void handlePayment(Order order);
    public void handleOrder(CartItem item, CustomerProfile customerProfile, Restaurant restaurant)
    {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String paymentMode = br.readLine();
            while(!paymentMode.equalsIgnoreCase(PaymentMode.UPI.toString()) && !paymentMode.equalsIgnoreCase(PaymentMode.CREDIT_CARD.toString()))
            {
                System.out.println("Please enter proper Payment mode");
                paymentMode = br.readLine();
            }
            String paymentType = br.readLine();
            while(!paymentType.equalsIgnoreCase(PaymentType.ADVANCE.toString()) && !paymentMode.equalsIgnoreCase(PaymentType.DELIVERY.toString()))
            {
                System.out.println("Please enter proper Payment type");
                paymentMode = br.readLine();
            }
            PaymentMode paymentModeEnum = PaymentMode.valueOf(paymentMode);
            PaymentType paymentTypeEnum = PaymentType.valueOf(paymentType);
            IPaymentStrategy paymentStrategy;
            switch (paymentModeEnum)
            {
                case PaymentMode.CREDIT_CARD -> {
                    System.out.println("Enter credit card number");
                    String cardNumber = br.readLine();
                    paymentStrategy = new CreditCardStrategy(cardNumber);
                }
                case UPI -> {
                    System.out.println("Enter UPI number");
                    String upi = br.readLine();
                    paymentStrategy = new UPIPaymentStrategy(upi);
                }
                default -> {
                    System.out.println("Invalid Payment type");
                    return;
                }
            }
            Order order = createOrder(paymentStrategy,paymentTypeEnum,item);
            DeliveryPartners deliveryPartners = findDeliveryPartner(restaurant.getLocation());
            if(deliveryPartners == null)
            {
                System.out.println("Delivery partner not available at the moment");
                return;
            }
            if(paymentTypeEnum==PaymentType.ADVANCE)
            {
                System.out.println("Making an advance payment");
                handlePayment(order);
            }
            double time = deliveryPartners.getLocation().getDistance(restaurant.getLocation().getX(), restaurant.getLocation().getY()) +
                    restaurant.getLocation().getDistance(customerProfile.getLocation().getX(), customerProfile.getLocation().getY());
            System.out.println("Taking " + time);
            Thread.sleep(2000);
            System.out.println("Delivered ");
            if(paymentTypeEnum==PaymentType.DELIVERY)
            {
                System.out.println("Making delivery payment");
                handlePayment(order);
            }
            deliveryPartnerManager.resetDeliveryPartnerAvailability(deliveryPartners);
        } catch (IOException e)
        {
            System.out.println("IO Exception" + e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
