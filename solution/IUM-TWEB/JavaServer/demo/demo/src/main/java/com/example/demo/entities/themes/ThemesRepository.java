package com.example.demo.entities.themes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ThemesRepository extends JpaRepository<Themes, ThemesId> {

    @Query("SELECT t FROM Themes t WHERE t.id = ?1")
    List<Themes> findById(Long id);

    @Query("SELECT DISTINCT t.theme FROM Themes t WHERE LOWER(t.theme) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<String> findDistinctByThemeContainingIgnoreCase(String q);
}