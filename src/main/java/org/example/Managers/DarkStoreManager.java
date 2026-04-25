package org.example.Managers;

import org.example.Entities.Location;
import org.example.Entities.Product;
import org.example.EntityInterfaces.IDarkStore;

import java.util.*;
import java.util.stream.Collectors;

public class DarkStoreManager {
    private DarkStoreManager darkStoreManager;
    private List<IDarkStore> darkStoreList;
    private DarkStoreManager()
    {
        darkStoreList = new ArrayList<>();
    }
    public DarkStoreManager getInstance() {
        if (darkStoreManager == null) {
            synchronized (DarkStoreManager.class) {
                if(darkStoreManager == null)
                {
                    darkStoreManager = new DarkStoreManager();
                }
            }
        }
        return darkStoreManager;
    }
    public IDarkStore getNearestDarkStore(int x, int y)
    {
        System.out.println("Fetching nearest DarkStore-------");
        Optional<IDarkStore> nearestDarkStore = darkStoreList.stream()
                .min(Comparator.comparing(darkStore -> darkStore.findDistance(x,y)));
        return nearestDarkStore.orElse(null);
    }
    public List<Product> getAllProducts()
    {
        System.out.println("Fetching all the products of all the Dark stores----------");
        return darkStoreList.stream().
                flatMap(store->store.getAllProducts().stream()).distinct().collect(Collectors.toList());
    }
    public void registerDarkStore(IDarkStore darkStore)
    {
        System.out.println("Register new Dark store -----------");
        darkStoreList.add(darkStore);
    }
    public void insertProduct(Product p, int q, Location location)
    {
        System.out.println("Inserting product into nearing dark store-----");
        Optional<IDarkStore> darkStore = Optional.ofNullable(darkStoreList.stream()
                .min(Comparator.comparing(store -> store.findDistance(location.getX(), location.getY())))
                .orElse(null));
        if(darkStore.isPresent())
        {
            darkStore.get().insertProduct(p,q);
        }
        else {
            System.out.println("Nearest DarkStore not found, hence unable to insert----------");
        }
    }
    public Product getProductFromNearestDarkStore(String productName, int q, Location location)
    {
        System.out.println("Fetching product from nearest Dark store-------");
        Optional<Product> product = darkStoreList.stream()
                .sorted(Comparator.comparing(darkStore -> darkStore.findDistance(location.getX(), location.getY())))
                .map(store-> store.getProduct(productName, q))
                .filter(Objects::nonNull)
                .findFirst();

        product.ifPresentOrElse(
                p-> System.out.println("Found product: " + p.getName()),
                ()-> System.out.println("Product not found in any store")
        );
        return product.orElse(null);
    }
}
