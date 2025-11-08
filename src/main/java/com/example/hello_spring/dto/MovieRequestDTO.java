package com.example.hello_spring.dto;

public class MovieRequestDTO {
    private String title;
    private String category;
    private double price;
    // not for the user
    private String internalRating;

    public MovieRequestDTO(String title, String category, double price) {
        this.title = title;
        this.category = category;
        this.price = price;
        // Not for user
        this.internalRating = "";
    }

    public MovieRequestDTO(String title, String category, double price, String internalRating) {
        this.title = title;
        this.category = category;
        this.price = price;
        this.internalRating = internalRating;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getInternalRating() {
        return internalRating;
    }

    public void setInternalRating(String rating) {
        this.internalRating = rating;
    }
}
