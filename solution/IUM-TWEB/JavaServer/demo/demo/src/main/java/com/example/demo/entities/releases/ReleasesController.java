package com.example.demo.entities.releases;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/releases")
public class ReleasesController {

    @Autowired
    private ReleasesService releasesService;

    @GetMapping("/by-movie")
    public ResponseEntity<List<ReleasesDTO>> getReleasesByMovie(@RequestParam Long movieId) {
        List<ReleasesDTO> dtos = releasesService.getReleasesByMovie(movieId);
        return ResponseEntity.ok(dtos);
    }
}