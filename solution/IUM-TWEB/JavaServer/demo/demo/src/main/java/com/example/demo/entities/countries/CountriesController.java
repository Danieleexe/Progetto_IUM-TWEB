package com.example.demo.entities.countries;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/countries")
public class CountriesController {

    @Autowired
    private CountriesRepository countriesRepository;

    @GetMapping("/by-movie")
    public ResponseEntity<List<CountriesDTO>> getCountriesByMovie(@RequestParam Long movieId) {
        List<Countries> countries = countriesRepository.getCountriesByMovieId(movieId);
        List<CountriesDTO> dtos = countries.stream()
                .map(c -> new CountriesDTO(c.getId(), c.getCountry()))
                .toList();
        if (countries.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/search")
    public List<String> searchCountries(@RequestParam String q) {
        return countriesRepository.searchCountriesByName(q);
    }
}