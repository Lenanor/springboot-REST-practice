package com.example.hello_spring.service;

import com.example.hello_spring.dto.MovieDetailDTO;
import com.example.hello_spring.dto.MovieRequestDTO;
import com.example.hello_spring.dto.MovieResponseDTO;
import com.example.hello_spring.mapper.MovieMapper;
import com.example.hello_spring.model.Movie;
import com.example.hello_spring.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    private final MovieRepository repository;
    private final MovieMapper mapper;

    public MovieService(MovieRepository repository, MovieMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<MovieResponseDTO> getMovies(String title, String category, Double maxPrice) {
        return repository.findMovies(title, category, maxPrice).stream()
                .map(mapper::toResponseDto)// .map(movie -> toResponseDto(movie))
                .toList();
    }



    public MovieDetailDTO getMovieByIdAndSort(int id, String sortBy) {
        return repository.findMovieById(id)
                .map(m -> mapper.toDetailDto(
                        m.getId(),
                        m.getTitle(),
                        m.getCategory(),
                        m.getPrice(),
                        sortBy
                )).orElse(null);
    }

//    private Movie toEntity(MovieRequestDTO request) {
//        Movie movie = new Movie();
//
//        if(!request.getTitle().isBlank()) {
//            movie.setTitle(request.getTitle());
//        }
//
//        if(!request.getCategory().isBlank()) {
//            movie.setCategory(request.getCategory());
//        }
//
//        if(request.getPrice() != 0.0) {
//            movie.setPrice(request.getPrice());
//        }
//
//        if(!request.getInternalRating().isBlank()) {
//            movie.setInternalRating(request.getInternalRating());
//        }
//
//        return movie;
//    }
}
