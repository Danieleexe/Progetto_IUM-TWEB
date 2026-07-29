package com.example.demo.entities.movies;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/movies")
public class MoviesController {

    @Autowired
    private MoviesService moviesService;
    @Autowired
    private MoviesRepository moviesRepository;

    @GetMapping
    public ResponseEntity<Page<MoviesDTO>> getAllMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String year,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String studio,
            @RequestParam(required = false) String language,
            @RequestParam(required = false) String rating,
            @RequestParam(required = false) String duration,
            @RequestParam(required = false) String order,
            @RequestParam(required = false) String theme 
    ) {
        Page<MoviesDTO> movies = moviesService.getMoviesPage(
            page, size, search, sort, year, genre, country, studio, language, rating, duration, order, theme
        );
        return ResponseEntity.ok(movies);
    }
     // Film con rating più alto (top 12)
    @GetMapping("/top-rated")
    public List<Movies> getTopRatedMovies() {
        return moviesRepository.findTop12ByOrderByRatingDesc();
    }
     
    // Trova il film con id
    @GetMapping("/{id}")
    public ResponseEntity<MoviesDTO> getMovieById(@PathVariable Long id) {
        return moviesRepository.findById(id)
            .map(movie -> new MoviesDTO(
                movie.getId(),
                movie.getName(),
                movie.getDate(),
                movie.getDescription(),
                movie.getMinute(),
                movie.getRating()
            ))
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // Trova i film per titolo
    @GetMapping("/by-name/{name}")
    public ResponseEntity<Movies> getMovieByName(@PathVariable String name) {
        System.out.println("[DEBUG] Ricerca film per nome: '" + name + "'");
        return moviesRepository.findFirstByNameIgnoreCase(name)
            .map(movie -> {
                System.out.println("[DEBUG] Film trovato: " + movie.getName() + " (ID: " + movie.getId() + ")");
                return ResponseEntity.ok(movie);
            })
            .orElseGet(() -> {
                System.out.println("[DEBUG] Nessun film trovato per nome: '" + name + "'");
                return ResponseEntity.notFound().build();
            });
    }

    // Film in uscita (anno > 2025)
    @GetMapping("/upcoming")
    public List<Movies> getUpcomingMovies() {
        return moviesRepository.findUpcomingMovies();
    }

    // Film italiani con rating più alto (top 12)
    @GetMapping("/top-italian")
    public List<Movies> getTopItalianMovies() {
        return moviesRepository.findTopItalianMovies();
    }

    // Filtri per ricerca film
    @GetMapping("/filters")
    public ResponseEntity<Object> getFilters() {
        return ResponseEntity.ok(Map.of(
            "countries", moviesService.getDistinctCountries(),
            "languages", moviesService.getDistinctLanguages(),
            "genres", moviesService.getDistinctGenres(),
            "themes", moviesService.getDistinctThemes() 
        ));
    }

}