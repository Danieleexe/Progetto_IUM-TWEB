package com.example.demo.entities.studios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/studios")
public class StudiosController {

    @Autowired
    private StudiosRepository studiosRepository;

    @Autowired
    private StudiosService studiosService;

    @GetMapping("/by-movie")
    public ResponseEntity<List<StudiosDTO>> getStudiosByMovie(@RequestParam Long movieId) {
        List<StudiosDTO> dtos = studiosService.getStudiosByMovie(movieId);
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/search")
    public List<String> searchStudios(@RequestParam String q) {
        return studiosRepository.searchStudiosByName(q);
    }
}