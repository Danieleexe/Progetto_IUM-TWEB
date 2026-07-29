package com.example.demo.entities.languages;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface LanguagesRepository extends JpaRepository<Languages, Long> {

    @Query("SELECT l FROM Languages l WHERE l.id = :id")
    List<Languages> findByMovieId(Long id);
}