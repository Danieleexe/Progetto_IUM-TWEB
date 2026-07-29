package com.example.demo.entities.actors;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ActorsService {

    @Autowired
    private ActorsRepository actorsRepository;

    public List<ActorsDTO> getAllActors() {
        return actorsRepository.findAll().stream()
                .map(actor -> new ActorsDTO(actor.getId(), actor.getName(), actor.getRole())) // Usa il costruttore con 3 parametri
                .collect(Collectors.toList());
    }

    public List<ActorsDTO> getActorsByMovieId(Long movieId) {
        return actorsRepository.findById(movieId).stream()
            .map(actor -> new ActorsDTO(actor.getId(), actor.getName(), actor.getRole())) // Usa il costruttore con 3 parametri
            .collect(Collectors.toList());
    }
}