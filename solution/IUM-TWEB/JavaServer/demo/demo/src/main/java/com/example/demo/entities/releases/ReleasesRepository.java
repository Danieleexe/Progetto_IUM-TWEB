package com.example.demo.entities.releases;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ReleasesRepository extends JpaRepository<Releases, ReleasesId> {
    
    @Query("SELECT r FROM Releases r WHERE r.id = :id")
    List<Releases> findByMovieId(Long id);
}