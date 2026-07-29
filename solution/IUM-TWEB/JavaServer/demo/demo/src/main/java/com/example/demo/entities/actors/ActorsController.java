package com.example.demo.entities.actors;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/actors")
public class ActorsController {

    @Autowired
    private ActorsService actorsService;
    @Autowired
    private ActorsRepository actorsRepository;
    
    
    @GetMapping("/by-movie")
    public ResponseEntity<List<ActorsDTO>> getActorsByMovie(@RequestParam Long movieId) {
        List<ActorsDTO> actorDTOs = actorsService.getActorsByMovieId(movieId);
        return ResponseEntity.ok(actorDTOs);
    }
    
    // Trova gli attori con id
    @GetMapping
    public ResponseEntity<List<ActorsDTO>> getAllActors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String sort) {

        Pageable pageable = PageRequest.of(page, size);

        if (search != null && !search.isEmpty()) {
            Page<Object[]> results = actorsRepository.findDistinctIdAndNameByNameContainingIgnoreCase(search, pageable);
            List<ActorsDTO> dtos = results.getContent().stream()
                .map(row -> new ActorsDTO((Long) row[0], (String) row[1], null)) // Usa il costruttore con 3 parametri
                .toList();
            return ResponseEntity.ok(dtos);
        } else {
            Page<Actors> actorsPage = actorsRepository.findAll(pageable);
            List<ActorsDTO> dtos = actorsPage.getContent().stream()
                .map(actor -> new ActorsDTO(actor.getId(), actor.getName(), actor.getRole())) // Usa il costruttore con 3 parametri
                .toList();
            return ResponseEntity.ok(dtos);
        }
    }
    // Trova gli attori per nome
    @GetMapping("/by-name/{name}")
    public ResponseEntity<List<Actors>> getActorByName(@PathVariable String name) {
        List<Actors> actors = actorsRepository.findByName(name);
        if (actors.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actors);
    }

    @GetMapping("/filter")
    public ResponseEntity<?> getActorsByFilters(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String movieName,
            @RequestParam(required = false) String sort) {

        Sort sortObj = Sort.unsorted();
        if ("id_asc".equalsIgnoreCase(sort)) {
            sortObj = Sort.by(Sort.Direction.ASC, "id");
        } else if ("id_desc".equalsIgnoreCase(sort)) {
            sortObj = Sort.by(Sort.Direction.DESC, "id");
        }

        Pageable pageable = PageRequest.of(page, size, sortObj);

        Page<Object[]> actorsPage = actorsRepository.findByFiltersWithMovieName(name, role, movieName, pageable);

        List<ActorsDTO> dtos = actorsPage.getContent().stream()
                .map(row -> new ActorsDTO((Long) row[0], (String) row[1], (String) row[2], (String) row[3])) // id, name, role, movieName
                .collect(Collectors.toList());

        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("actors", dtos);
        response.put("totalPages", actorsPage.getTotalPages());
        response.put("currentPage", actorsPage.getNumber());
        return ResponseEntity.ok(response);
    }
}