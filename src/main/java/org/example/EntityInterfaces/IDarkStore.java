package org.example.EntityInterfaces;

import org.example.Entities.Product;

import java.util.List;

public interface IDarkStore {
    public double findDistance(int x1, int y1);
    public void insertProduct(Product p, int q);
    public Product getProduct(String name, int q);
    public List<Product> getAllProducts();
    public double getProductPrice(String name, int q);
}
