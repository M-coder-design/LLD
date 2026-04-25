package org.example.Entities;

import org.example.EntityInterfaces.IDarkStore;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class DarkStore implements IDarkStore {
    String darkStoreId;
    Location location;
    ConcurrentMap<Product, Integer> stock;
    public DarkStore(Location location)
    {
        this.darkStoreId = String.format("%d_darkstore",new Random().nextInt(10));
        this.location = location;
        stock = new ConcurrentHashMap<>();
    }
    public double findDistance(int x1, int y1)
    {
        return location.findDistance(x1,y1);
    }
    public void insertProduct(Product p, int q)
    {
        stock.put(p,q);
    }
    public Product getProduct(String name, int q)
    {
        Product product = stock.keySet().stream()
                .filter(p->p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);

        if(stock.get(product)<q)
        {
            stock.put(product, stock.get(product)-q);
        }
        else if(stock.get(product)==q)
        {
            stock.remove(product);
        }else{
            System.out.println((product == null) ? String.format("%s is not present", name): String.format("%s is not present in %d quantity", name, q));
            return null;
        }
        return product;
    }
    public List<Product> getAllProducts()
    {
        return stock.keySet().stream().toList();
    }
    public double getProductPrice(String name, int q)
    {
        Product product = getProduct(name,q);
        if(product != null)
            return product.getPrice() * q;
        return 0.0;
    }
}
