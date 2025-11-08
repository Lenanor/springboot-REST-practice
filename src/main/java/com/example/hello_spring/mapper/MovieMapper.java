package com.example.hello_spring.mapper;

import com.example.hello_spring.dto.MovieDetailDTO;
import com.example.hello_spring.dto.MovieResponseDTO;
import com.example.hello_spring.model.Movie;
import org.springframework.stereotype.Component;

@Component
public class MovieMapper {

    public MovieResponseDTO toResponseDto(Movie movie) {
        return new MovieResponseDTO(
                movie.getId(),
                movie.getTitle(),
                movie.getCategory(),
                movie.getPrice()
        );
    }

    public MovieDetailDTO toDetailDto(int id, String title, String category, double price, String sortBy) {
        return new MovieDetailDTO(
                id,
                title,
                category,
                price,
                sortBy
        );
    }
}
