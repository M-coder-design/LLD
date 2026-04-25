package org.example.DTO;

public class ProductDTO {
    String name;
    int q;

    public ProductDTO(String name, int q) {
        this.name = name;
        this.q = q;
    }

    public String getName() {
        return name;
    }

    public int getQ() {
        return q;
    }
}
