package com.example.hello_spring.dto;

import com.example.hello_spring.model.Product;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class ProductDTO {
    private int id;

    @NotBlank
    private String name;

    @Positive
    private double price;

    // Jackson
    public ProductDTO() {}

    // Konstruktor för request
    public ProductDTO(String name, double price) {
        this.id = -1; // defaultvärde
        this.name = name;
        this.price = price;
    }

    // Konstruktor för response (från entity)
    public ProductDTO(Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.price = product.getPrice();
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getId() {
        return id;
    }
}

