package com.example.demo.entities.themes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/themes")
public class ThemesController {

    @Autowired
    private ThemesService themesService;


    @Autowired
    private ThemesRepository themesRepository;

    @GetMapping("/search")
    public List<String> searchThemes(@RequestParam String q) {
        return themesRepository.findDistinctByThemeContainingIgnoreCase(q);
    }

    @GetMapping("/by-movie")
    public ResponseEntity<List<ThemesDTO>> getThemesByMovie(@RequestParam Long movieId) {
        List<ThemesDTO> dtos = themesService.getThemesByMovie(movieId);
        return ResponseEntity.ok(dtos);
    }
}