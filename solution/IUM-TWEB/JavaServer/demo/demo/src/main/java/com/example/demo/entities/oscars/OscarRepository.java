package com.example.demo.entities.oscars;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OscarRepository extends JpaRepository<Oscars, Long> {

    @Query(value = "SELECT o.id, o.year_film, o.year_ceremony, o.ceremony, o.category, o.name, o.film, o.winner " +
                   "FROM oscars o " +
                   "WHERE " +
                   "(:yearFilm IS NULL OR o.year_film = :yearFilm) AND " +
                   "(:actorName IS NULL OR LOWER(o.name) LIKE LOWER(CONCAT('%', :actorName, '%'))) AND " +
                   "(:movieName IS NULL OR LOWER(o.film) LIKE LOWER(CONCAT('%', :movieName, '%'))) AND " +
                   "(:category IS NULL OR LOWER(o.category) = LOWER(:category)) AND " +
                   "(:winner IS NULL OR o.winner = :winner)",
           countQuery = "SELECT COUNT(*) FROM oscars o " +
                        "WHERE " +
                        "(:yearFilm IS NULL OR o.year_film = :yearFilm) AND " +
                        "(:actorName IS NULL OR LOWER(o.name) LIKE LOWER(CONCAT('%', :actorName, '%'))) AND " +
                        "(:movieName IS NULL OR LOWER(o.film) LIKE LOWER(CONCAT('%', :movieName, '%'))) AND " +
                        "(:category IS NULL OR LOWER(o.category) = LOWER(:category)) AND " +
                        "(:winner IS NULL OR o.winner = :winner)",
           nativeQuery = true)
    Page<Object[]> findByFilters(
        @Param("yearFilm") Integer yearFilm,
        @Param("actorName") String actorName,
        @Param("movieName") String movieName,
        @Param("category") String category,
        @Param("winner") Boolean winner,
        Pageable pageable
    );

    Optional<Oscars> findOscarById(@Param("id") Long id);

    // Trova gli Oscar per nome o film
    Page<Oscars> findByNameContainingIgnoreCaseOrFilmContainingIgnoreCase(String name, String film, Pageable pageable);

    @Query("SELECT DISTINCT o.category FROM Oscars o WHERE o.category IS NOT NULL ORDER BY o.category ASC")
    List<String> findDistinctCategories();
}