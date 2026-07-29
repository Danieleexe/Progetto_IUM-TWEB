package com.example.demo.entities.posters;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PostersService {

    @Autowired
    private PostersRepository postersRepository;

    public List<PostersDTO> getAllPosters() {
        return postersRepository.findAll().stream()
                .map(poster -> new PostersDTO(poster.getId(), poster.getLink()))
                .collect(Collectors.toList());
    }

}