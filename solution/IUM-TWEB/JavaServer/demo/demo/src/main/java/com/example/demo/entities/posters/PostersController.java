package com.example.demo.entities.posters;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/posters")
public class PostersController {

    @Autowired
    private PostersService postersService;

    @Autowired
    private PostersRepository postersRepository;


    @GetMapping
    public ResponseEntity<List<PostersDTO>> getAllPosters() {
        List<PostersDTO> posters = postersService.getAllPosters();
        return ResponseEntity.ok(posters);
    }

     @GetMapping("/by-movie")
    public ResponseEntity<List<PostersDTO>> getPosterByMovie(@RequestParam Long movieId) {
        List<Posters> posters = postersRepository.findByMovieId(movieId);
        List<PostersDTO> dtos = posters.stream()
            .map(c -> new PostersDTO(c.getId(), c.getLink()))
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
}