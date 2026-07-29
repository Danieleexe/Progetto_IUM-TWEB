package com.example.demo.entities.studios;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudiosService {

    @Autowired
    private StudiosRepository studiosRepository;

    public List<StudiosDTO> getStudiosByMovie(Long id) {
        List<Studios> studios = studiosRepository.findById(id);
        return studios.stream()
                .map(s -> new StudiosDTO(s.getId(), s.getStudio()))
                .collect(Collectors.toList());
    }
}