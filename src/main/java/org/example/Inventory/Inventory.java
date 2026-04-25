package org.example.Inventory;

import org.example.DTO.CancelProductDTO;
import org.example.DTO.ProductDTO;
import org.example.Entities.Location;
import org.example.Entities.Product;
import org.example.EntityInterfaces.IDarkStore;
import org.example.Managers.DarkStoreManager;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Inventory {
    private DarkStoreManager darkStoreManager;
    public List<Product> getAllProducts()
    {
        return darkStoreManager.getAllProducts();
    }
    public List<Product> fetchProducts(List<ProductDTO> productDTOS, Location location)
    {
        System.out.println("Fetching products from the nearest dark store-------------");
        return productDTOS.stream()
                .map(product -> {
                    Product p = darkStoreManager.getProductFromNearestDarkStore(
                            product.getName(), product.getQ(), location);

                    if (p != null) {
                        System.out.println("Found product: " + p.getName());
                        return p;
                    } else {
                        System.out.println("Product " + product.getName() + " not found");
                        return null; // will be filtered out later
                    }
                })
                .filter(Objects::nonNull)
                .toList();
    }
    public void CancelOrder(List<CancelProductDTO> products, Location location)
    {
        System.out.println("Canceling order for the dark stores-------------");
        products.stream().forEach(product -> {
            IDarkStore darkStore = darkStoreManager.getNearestDarkStore(location.getX(), location.getY());
            darkStore.insertProduct(product.getP(), product.getQuantity());
            System.out.println(String.format("Inserted Product : %s into darkstore", product.getP().getName()));
        });
    }
}
