package com.example.demo.entities.genres;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;


public class GenresService {
    
    @Autowired
    private GenresRepository genresRepository;

    public List<GenresDTO> getAllGenres() {
        List<Genres> genres = genresRepository.findAll();
        return genres.stream()
                     .map(genre -> new GenresDTO(genre.getId(), genre.getgenre()))
                     .collect(Collectors.toList());
    }

    // Add other service methods as needed
}
