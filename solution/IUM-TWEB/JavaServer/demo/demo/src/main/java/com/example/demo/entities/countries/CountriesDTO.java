package com.example.demo.entities.countries;

public class CountriesDTO {

    private Long id;
    private String country;

    // Constructor
    public CountriesDTO(Long id, String country) {
        this.id = id;
        this.country = country;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}