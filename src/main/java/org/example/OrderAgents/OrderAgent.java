package org.example.OrderAgents;

import org.example.Entities.CartItem;
import org.example.Entities.DeliveryPartners;
import org.example.Entities.Location;
import org.example.Entities.Order;
import org.example.Enums.PaymentMode;
import org.example.Enums.PaymentType;
import org.example.Managers.OrderManager;
import org.example.PaymentStrategy.IPaymentStrategy;
import org.example.Store.IDBStore;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;

public class OrderAgent extends OrderManager {
    public OrderAgent()
    {
        super();
    }
    @Override
    protected Order createOrder(IPaymentStrategy paymentStrategy, PaymentType paymentType, CartItem item) {
        return new Order(paymentStrategy,paymentType,item);
    }

    protected DeliveryPartners findDeliveryPartner(Location location)
    {
        try{
            return deliveryPartnerManager.findDeliveryPartner(location);
        }catch (IOException e)
        {
            System.out.println("Exception : " + e.getMessage());
            return null;
        }
    }

    protected void handlePayment(Order order)
    {
//        try {
//            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//            String paymentMode = br.readLine();
//            while(!paymentMode.equalsIgnoreCase(PaymentMode.UPI.toString()) && !paymentMode.equalsIgnoreCase(PaymentMode.CREDIT_CARD.toString()))
//            {
//                System.out.println("Please enter proper Payment mode");
//                paymentMode = br.readLine();
//            }
//            String paymentType = br.readLine();
//            while(!paymentType.equalsIgnoreCase(PaymentType.ADVANCE.toString()) && !paymentMode.equalsIgnoreCase(PaymentType.DELIVERY.toString()))
//            {
//                System.out.println("Please enter proper Payment type");
//                paymentMode = br.readLine();
//            }
//
//        } catch (IOException e)
//        {
//            System.out.println("IO Exception" + e.getMessage());
//        }
        order.getPaymentStrategy().makePayment(order.getCartItem().totalPrice());
    }
}
