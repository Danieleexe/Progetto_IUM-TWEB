package com.example.demo.entities.studios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StudiosRepository extends JpaRepository<Studios, StudiosId> {
    
    @Query("SELECT s FROM Studios s WHERE s.id = ?1")
    List<Studios> findById(Long id);

    @Query("SELECT DISTINCT s.studio FROM Studios s WHERE LOWER(s.studio) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<String> searchStudiosByName(String q);
}