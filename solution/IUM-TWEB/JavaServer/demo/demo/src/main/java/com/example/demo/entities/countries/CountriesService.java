package com.example.demo.entities.countries;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CountriesService {

    @Autowired
    private CountriesRepository countriesRepository;

    public List<CountriesDTO> getAllCountries() {
        return countriesRepository.findAll().stream()
                .map(country -> new CountriesDTO(
                        country.getId(),
                        country.getCountry()
                ))
                .collect(Collectors.toList());
    }
}