package com.example.demo.entities.oscars;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/oscars")
public class OscarController {

    @Autowired
    private OscarRepository oscarsRepository;

    @Autowired
    private OscarsService oscarsService;

    // Trova gli Oscar per nome o film
    // Restituisce una lista di Oscar con paginazione e ordinamento + filtri searchbar
    @GetMapping
    public java.util.Map<String, Object> getAllOscars(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "30") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) Integer yearFilm,
            @RequestParam(required = false) String actorName,
            @RequestParam(required = false) String movieName,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean winner
    ) {

        // Mappa i valori di sort dalla UI ai campi del database
        Sort sortObj = Sort.unsorted();
        if ("yearFilm_asc".equalsIgnoreCase(sort)) {
            sortObj = Sort.by(Sort.Direction.ASC, "yearFilm");
        } else if ("yearFilm_desc".equalsIgnoreCase(sort)) {
            sortObj = Sort.by(Sort.Direction.DESC, "yearFilm");
        }

        Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size, sortObj);

        // Se sono presenti filtri avanzati, usali
        if (yearFilm != null || (actorName != null && !actorName.isEmpty()) ||
            (movieName != null && !movieName.isEmpty()) ||
            (category != null && !category.isEmpty()) ||
            winner != null) {

            Page<OscarsDTO> oscarsPage = oscarsService.getOscarsPage(pageable, yearFilm, actorName, movieName, category, winner);
            java.util.Map<String, Object> response = new java.util.HashMap<>();
            response.put("oscars", oscarsPage.getContent());
            response.put("totalPages", oscarsPage.getTotalPages());
            response.put("currentPage", oscarsPage.getNumber());
            return response;
        }

        // Filtro semplice di ricerca (search su nome o film)
        Page<Oscars> oscarsPage;
        if (search != null && !search.isEmpty()) {
            oscarsPage = oscarsRepository.findByNameContainingIgnoreCaseOrFilmContainingIgnoreCase(search, search, pageable);
        } else {
            oscarsPage = oscarsRepository.findAll(pageable);
        }

        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("oscars", oscarsPage.getContent());
        response.put("totalPages", oscarsPage.getTotalPages());
        response.put("currentPage", oscarsPage.getNumber());
        return response;
    }

    // Trova l'oscar con id
    @GetMapping("/{id}")
    public Oscars getOscarById(@PathVariable Long id) {
        return oscarsRepository.findById(id).orElse(null);
    }

    // Endpoint per il dropdown delle categorie distinte
    @GetMapping("/categories")
    public List<String> getCategories() {
        return oscarsRepository.findDistinctCategories();
    }
}