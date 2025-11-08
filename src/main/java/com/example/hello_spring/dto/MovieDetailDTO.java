package com.example.hello_spring.dto;

public class MovieDetailDTO {
    private int id;
    private String title;
    private String category;
    private double price;
    private String sortBy;

    public MovieDetailDTO(int id, String title, String category, double price, String sortBy) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.price = price;
        this.sortBy = sortBy;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public String getSortBy() {
        return sortBy;
    }
}
