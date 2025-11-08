package com.example.hello_spring.controller;

import com.example.hello_spring.dto.MovieDetailDTO;
import com.example.hello_spring.dto.MovieResponseDTO;
import com.example.hello_spring.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @GetMapping
    public List<MovieResponseDTO> getMovies(
        @RequestParam(required = false) String title,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) Double maxPrice
    ) {
        return service.getMovies(title, category, maxPrice);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieDetailDTO> getMovieByIdAndSort(
        @PathVariable int id,
        @RequestParam(defaultValue = "none") String sortBy
    ) {
        MovieDetailDTO dto =  service.getMovieByIdAndSort(id, sortBy);

        if (dto != null) {
            return ResponseEntity.ok(dto); // status 200 + body
        } else {
            return ResponseEntity.notFound().build(); // 404
        }
    }
}
