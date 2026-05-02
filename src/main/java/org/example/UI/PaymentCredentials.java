package org.example.UI;

import org.example.Enums.GatewayType;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PaymentCredentials {
    public static String takeUserInput(GatewayType type) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        if(type.equals(GatewayType.UPI))
        {
            System.out.println("Enter phone number");
            String phoneNo = br.readLine();
            boolean isValid = phoneNo.matches("^[6-9]\\d{9}$");
            if(isValid)
                return phoneNo;
            while(!isValid)
            {
                System.out.println("Please enter a proper phone number");
                phoneNo = br.readLine();
                isValid = phoneNo.matches("^[6-9]\\d{9}$");
            }
            return phoneNo;
        }
        if(type.equals(GatewayType.RAZORPAY))
        {
            System.out.println("Enter card number");
            String cardNo = br.readLine();
            boolean isValid = cardNo.matches("^[10-12]\\d{9}$");
            if(isValid)
                return cardNo;
            while(!isValid)
            {
                System.out.println("Please enter a proper phone number");
                cardNo = br.readLine();
                isValid = cardNo.matches("^[6-9]\\d{9}$");
            }
            return cardNo;
        }
        return "";
    }
}
