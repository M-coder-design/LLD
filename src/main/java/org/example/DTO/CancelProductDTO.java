package org.example.DTO;

import org.example.Entities.Product;

public class CancelProductDTO {
    Product p;
    int quantity;

    public CancelProductDTO(Product p, int quantity) {
        this.p = p;
        this.quantity = quantity;
    }

    public Product getP() {
        return p;
    }

    public int getQuantity() {
        return quantity;
    }
}
