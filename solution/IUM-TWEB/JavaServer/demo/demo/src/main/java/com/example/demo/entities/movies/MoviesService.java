package com.example.demo.entities.movies;

import java.math.BigInteger;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;

@Service
public class MoviesService {

    @Autowired
    private MoviesRepository moviesRepository;

   public Page<MoviesDTO> getMoviesPage(
        int page,
        int size,
        String search,
        String sort,
        String year,
        String genre,
        String country,
        String studio,
        String language,
        String rating,
        String duration,
        String order,
        String theme 
) {
    Sort sortObj = Sort.unsorted();
    if (sort != null && !sort.isEmpty()) {
        Sort.Direction direction = "desc".equalsIgnoreCase(order) ? Sort.Direction.DESC : Sort.Direction.ASC;
        switch (sort) {
            case "id":
                sortObj = Sort.by(direction, "id");
                break;
            case "rating":
                sortObj = Sort.by(direction, "rating");
                break;
            case "duration":
                sortObj = Sort.by(direction, "minute");
                break;
            default:
                sortObj = Sort.unsorted();
        }
    }
    Pageable pageable = PageRequest.of(page, size, sortObj);


    Page<MoviesDTO> moviesPage = moviesRepository.searchMoviesForDTO(
        search, year, genre, country, studio, language, rating, duration, theme, pageable
    ).map(result -> new MoviesDTO(
        (Long) result[0],                 // id
        (String) result[1],               // name
        (String) result[2],               // date
        (String) result[3],               // description
        (Integer) result[4],              // minute
        (Double) result[5]                // rating
    ));

    return moviesPage;
}

public List<String> getDistinctCountries() {
    return moviesRepository.findDistinctCountries();
}

public List<String> getDistinctLanguages() {
    return moviesRepository.findDistinctLanguages();
}

public List<String> getDistinctGenres() {
    return moviesRepository.findDistinctGenres();
}

public List<String> getDistinctThemes() {
    return moviesRepository.findDistinctThemes();
}
}