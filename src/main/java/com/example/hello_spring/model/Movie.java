package com.example.hello_spring.model;

public class Movie {
    private int id;
    private String title;
    private String category;
    private double price;
    // Not for user
    private String internalRating;

    public Movie() {}

    public Movie(int id, String title, String category, double price, String internalRating) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.price = price;
        this.internalRating = internalRating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public void setInternalRating(String internalRating) {
        this.internalRating = internalRating;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                '}';
    }
}
