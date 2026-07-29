package com.example.demo.entities.genres;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GenresRepository extends JpaRepository<Genres, Long> {
    
    @Query("SELECT g FROM Genres g WHERE g.id = :id")
    List<Genres> findByMovieId(Long id);
    
    @Query("SELECT DISTINCT g.genre FROM Genres g WHERE LOWER(g.genre) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<String> searchGenresByName(String q);
}
