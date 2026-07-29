package com.example.demo.entities.themes;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ThemesService {

    @Autowired
    private ThemesRepository themesRepository;

    public List<ThemesDTO> getThemesByMovie(Long id) {
        List<Themes> themes = themesRepository.findById(id);
        return themes.stream()
                .map(t -> new ThemesDTO(t.getId(), t.getTheme()))
                .collect(Collectors.toList());
    }
}