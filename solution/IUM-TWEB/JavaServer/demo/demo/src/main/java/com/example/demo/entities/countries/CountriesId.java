package com.example.demo.entities.countries;
import java.util.Objects;

public class CountriesId {
    
    private Long id;
    private String country;

    // Constructor
    public CountriesId(Long id, String country) {
        this.id = id;
        this.country = country;
    }

   //empty constructor
    public CountriesId() {
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CountriesId)) return false;
        CountriesId that = (CountriesId) o;
        return id.equals(that.id) && country.equals(that.country);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, country);
    }
  
    
}
