package com.example.demo.entities.crews;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CrewsRepository extends JpaRepository<Crews, Long> {
   @Query("SELECT c FROM Crews c WHERE c.id = :id")
    List<Crews> findByMovieId(Long id);
    
    // Trova i membri del cast e della troupe per nome
    Page<Crews> findByNameContainingIgnoreCase(String name, Pageable pageable);
    
    // Trova i membri del cast e della troupe per nome
    List<Crews> findByNameIgnoreCase(String name);

    @Query(value = "SELECT c.id AS crewId, c.name AS crewName, c.role AS crewRole, m.name AS movieName " +
                "FROM crew c " +
                "JOIN movies m ON c.id = m.id " +
                "WHERE " +
                "(:name IS NULL OR LOWER(CAST(c.name AS TEXT)) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
                "(:role IS NULL OR LOWER(CAST(c.role AS TEXT)) = LOWER(:role)) AND " +
                "(:movieName IS NULL OR LOWER(CAST(m.name AS TEXT)) LIKE LOWER(CONCAT('%', :movieName, '%')))",
        nativeQuery = true)
    Page<Object[]> findByFiltersWithMovieName(@Param("name") String name,
                                            @Param("role") String role,
                                            @Param("movieName") String movieName,
                                            Pageable pageable);

    @Query("SELECT DISTINCT c.role FROM Crews c ORDER BY c.role ASC")
    List<String> findDistinctRoles();
}