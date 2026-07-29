package com.example.demo.entities.actors;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ActorsRepository extends JpaRepository<Actors, ActorsId> {
   List<Actors> findById(Long id); // id = movie id
   
   @Query("SELECT MIN(a.id) as id, a.name FROM Actors a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%')) GROUP BY a.name")
   Page<Object[]> findDistinctIdAndNameByNameContainingIgnoreCase(@Param("name") String name, Pageable pageable);

   List<Actors> findByName(String name);

    @Query(value = "SELECT a.id AS actorId, a.name AS actorName, a.role AS actorRole, m.name AS movieName " +
               "FROM actors a " +
               "JOIN movies m ON a.id = m.id " +
               "WHERE " +
               "(:name IS NULL OR LOWER(CAST(a.name AS TEXT)) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
               "(:role IS NULL OR LOWER(CAST(a.role AS TEXT)) = LOWER(:role)) AND " +
               "(:movieName IS NULL OR LOWER(CAST(m.name AS TEXT)) LIKE LOWER(CONCAT('%', :movieName, '%')))",
       nativeQuery = true)
Page<Object[]> findByFiltersWithMovieName(@Param("name") String name,
                                          @Param("role") String role,
                                          @Param("movieName") String movieName,
                                          Pageable pageable);
}