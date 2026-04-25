package org.example.Entities;

import java.util.Random;

public class Product {
    String sku;
    String name;
    double price;
    public Product(String name, double price)
    {
        this.sku = String.format("%d_product_%s",new Random().nextInt(10),name);
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
