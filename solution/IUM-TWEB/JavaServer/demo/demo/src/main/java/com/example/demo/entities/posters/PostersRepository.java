package com.example.demo.entities.posters;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PostersRepository extends JpaRepository<Posters, PostersId> {
    // Se vuoi una query personalizzata per movieId:
    @Query("SELECT p FROM Posters p WHERE p.id = :id")
    List<Posters> findByMovieId(Long id);
}