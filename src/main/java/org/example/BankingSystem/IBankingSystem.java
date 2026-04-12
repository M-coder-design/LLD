package org.example.BankingSystem;

public interface IBankingSystem {
    boolean processPayment(double amount, String sender, String receiver);
}
