package com.example.demo.entities.countries;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CountriesRepository extends JpaRepository<Countries, Long> {
    @Query("SELECT c FROM Countries c WHERE c.id = :id")
    List<Countries> getCountriesByMovieId(Long id);

    @Query("SELECT DISTINCT c.country FROM Countries c WHERE LOWER(c.country) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<String> searchCountriesByName(String q);
}