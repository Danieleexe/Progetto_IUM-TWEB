package com.example.demo.entities.crews;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CrewsService {

    @Autowired
    private CrewsRepository crewsRepository;

    public List<CrewsDTO> getAllCrews() {
        return crewsRepository.findAll().stream()
                .map(crew -> new CrewsDTO(
                        crew.getId(),
                        crew.getRole(),
                        crew.getName() // Usa il costruttore con 3 parametri
                ))
                .collect(Collectors.toList());
    }
}