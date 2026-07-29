package com.example.demo.entities.languages;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/languages")
public class LanguagesController {

    @Autowired
    private LanguagesRepository languagesRepository;

    @GetMapping("/by-movie")
    public ResponseEntity<List<LanguagesDTO>> getLanguagesByMovie(@RequestParam Long movieId) {
        List<Languages> langs = languagesRepository.findByMovieId(movieId);
        List<LanguagesDTO> dtos = langs.stream()
            .map(l -> new LanguagesDTO(l.getId(), l.getDummy(), l.getLanguage(), l.getType()))
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
}