package org.example.BankingSystem;

public class UPIBankingSystem implements IBankingSystem{
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing a payment of amount : " + amount + "through UPI");
        return true;
    }
}
