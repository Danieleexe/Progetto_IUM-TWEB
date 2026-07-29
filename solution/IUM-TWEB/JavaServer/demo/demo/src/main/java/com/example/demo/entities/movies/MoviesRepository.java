package com.example.demo.entities.movies;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MoviesRepository extends JpaRepository<Movies, Long> {

    // Metodo per cercare film per nome (case-insensitive) e paginato
    Page<Movies> findByNameContainingIgnoreCase(String name, Pageable pageable);

    @Query(value = "SELECT * FROM movies WHERE rating IS NOT NULL ORDER BY rating DESC LIMIT 12", nativeQuery = true)
    List<Movies> findTop12ByOrderByRatingDesc();

    // Trova i film per nome (case-insensitive)
    Optional<Movies> findFirstByNameIgnoreCase(String name);

    // Trova i film in uscita (anno > 2025)
    @Query(value = "SELECT * FROM movies WHERE date ~ '^[0-9]+' AND CAST(split_part(date, '.', 1) AS INTEGER) > 2025 ORDER BY date ASC LIMIT 12", nativeQuery = true)
    List<Movies> findUpcomingMovies();

    // Trova i film con rating più alto in Italia (top 12)
    @Query(value = "SELECT DISTINCT m.* FROM movies m " +
                   "JOIN countries c ON m.id = c.id " +
                   "JOIN languages l ON m.id = l.id " +
                   "WHERE c.country ILIKE '%Italy%' " +
                   "AND l.language ILIKE 'Italian' AND l.type = 'Primary language' " +
                   "AND m.rating IS NOT NULL " +
                   "ORDER BY m.rating DESC LIMIT 12", nativeQuery = true)
    List<Movies> findTopItalianMovies();

    @Query(value = """
        SELECT DISTINCT m.id, m.name, m.date, m.description, m.minute, m.rating
        FROM movies m
        WHERE
            (:search IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :search, '%')))
            AND (:year IS NULL OR m.date LIKE CONCAT(:year, '%'))
            AND (
                :genre IS NULL OR EXISTS (
                    SELECT 1 FROM genres g WHERE g.id = m.id AND LOWER(g.genre) LIKE LOWER(CONCAT('%', :genre, '%'))
                )
            )
            AND (
                :country IS NULL OR EXISTS (
                    SELECT 1 FROM countries c WHERE c.id = m.id AND LOWER(c.country) LIKE LOWER(CONCAT('%', :country, '%'))
                )
            )
            AND (
                :studio IS NULL OR EXISTS (
                    SELECT 1 FROM studios s WHERE s.id = m.id AND LOWER(s.studio) LIKE LOWER(CONCAT('%', :studio, '%'))
                )
            )
            AND (
                :language IS NULL OR EXISTS (
                    SELECT 1 FROM languages l WHERE l.id = m.id AND LOWER(l.language) LIKE LOWER(CONCAT('%', :language, '%'))AND l.type = 'Primary language'
                )
            )
            AND (
                :theme IS NULL OR EXISTS (
                    SELECT 1 FROM themes t WHERE t.id = m.id AND LOWER(t.theme) LIKE LOWER(CONCAT('%', :theme, '%'))
                )
            )
            AND (:rating IS NULL OR (
                CASE 
                    WHEN :rating = 'null' THEN m.rating IS NULL
                    WHEN :rating = '0' THEN m.rating BETWEEN 0 AND 0.99
                    WHEN :rating = '1' THEN m.rating BETWEEN 1 AND 1.99
                    WHEN :rating = '2' THEN m.rating BETWEEN 2 AND 2.99
                    WHEN :rating = '3' THEN m.rating BETWEEN 3 AND 3.99
                    WHEN :rating = '4' THEN m.rating BETWEEN 4 AND 4.99
                    WHEN :rating = '5' THEN m.rating = 5
                    ELSE TRUE
                END
            ))
            AND (:duration IS NULL OR (
                CASE 
                    WHEN :duration = 'null' THEN m.minute IS NULL
                    WHEN :duration = 'less60' THEN m.minute < 60
                    WHEN :duration = '60to120' THEN m.minute BETWEEN 60 AND 120
                    WHEN :duration = 'more120' THEN m.minute > 120
                    ELSE TRUE
                END
            ))
        """, nativeQuery = true)
    Page<Object[]> searchMoviesForDTO(
        String search,
        String year,
        String genre,
        String country,
        String studio,
        String language,
        String rating,
        String duration,
        String theme,
        Pageable pageable
    );

    @Query(value = "SELECT DISTINCT c.country FROM countries c ORDER BY c.country", nativeQuery = true)
    List<String> findDistinctCountries();

    @Query(value = "SELECT DISTINCT l.language FROM languages l ORDER BY l.language", nativeQuery = true)
    List<String> findDistinctLanguages();

    @Query(value = "SELECT DISTINCT g.genre FROM genres g ORDER BY g.genre", nativeQuery = true)
    List<String> findDistinctGenres();

    @Query(value = "SELECT DISTINCT t.theme FROM themes t ORDER BY t.theme", nativeQuery = true)
    List<String> findDistinctThemes();
}