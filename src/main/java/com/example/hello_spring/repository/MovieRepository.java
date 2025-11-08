package com.example.hello_spring.repository;

import com.example.hello_spring.model.Movie;
import com.example.hello_spring.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class MovieRepository {
    private final List<Movie> movies = new ArrayList<>();

    public MovieRepository() {
        movies.add(new Movie(1, "Control", "Biographical drama", 120.00, "Good"));
        movies.add(new Movie(2, "Breakfast at Tiffany's", "Romantic comedy", 130.00, "Good"));
        movies.add(new Movie(3, "Big Lebowski", "Crime comedy", 160.50, "Excellent"));
        movies.add(new Movie(4, "Brideshead Revisited", "Drama", 150.50, "Excellent"));
        movies.add(new Movie(5, "Dirty Dancing", "Romantic drama", 115.00, "Average"));
    }


    public List<Movie> findMovies(String title, String category, Double maxPrice) {
        return movies.stream()
                .filter(m -> title == null || m.getTitle().toLowerCase().contains(title.toLowerCase()))
                .filter(m -> category == null || m.getCategory().toLowerCase().contains(category))
                .filter(m -> maxPrice == null || m.getPrice() <= maxPrice)
                .toList();
    }

    public Optional<Movie> findMovieById(int id) {
        return movies.stream()
                .filter(m -> m.getId() == id)
                .findFirst();
    }
}
