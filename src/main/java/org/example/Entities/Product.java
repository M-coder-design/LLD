package org.example.Entities;

public class Product {
    private String name;
    private double price;
    private boolean isDiscountApplicable;

    public Product(String name, double price, boolean isDiscountApplicable) {
        this.name = name;
        this.price = price;
        this.isDiscountApplicable = isDiscountApplicable;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isDiscountApplicable() {
        return isDiscountApplicable;
    }

    public void setDiscountApplicable(boolean discountApplicable) {
        isDiscountApplicable = discountApplicable;
    }
}
