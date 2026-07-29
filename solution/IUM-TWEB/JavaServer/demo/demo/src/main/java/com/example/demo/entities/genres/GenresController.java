package com.example.demo.entities.genres;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/genres")
public class GenresController {

    @Autowired
    private GenresRepository genresRepository;

    @GetMapping("/by-movie")
    public ResponseEntity<List<GenresDTO>> getCrewsByMovie(@RequestParam Long movieId) {
        List<Genres> crews = genresRepository.findByMovieId(movieId);
        List<GenresDTO> dtos = crews.stream()
            .map(c -> new GenresDTO(c.getId(), c.getgenre()))
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/search")
    public List<String> searchGenres(@RequestParam String q) {
        return genresRepository.searchGenresByName(q);
    }
}