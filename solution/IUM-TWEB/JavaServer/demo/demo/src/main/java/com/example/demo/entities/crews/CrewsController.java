package com.example.demo.entities.crews;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/crews")
public class CrewsController {

   @Autowired
    private CrewsRepository crewsRepository;
    
    // Trova i membri del cast e della troupe per id
    @GetMapping("/by-movie")
    public ResponseEntity<List<CrewsDTO>> getCrewsByMovie(@RequestParam Long movieId) {
        List<Crews> crews = crewsRepository.findByMovieId(movieId);
        List<CrewsDTO> dtos = crews.stream()
            .map(c -> new CrewsDTO(c.getId(), c.getRole(), c.getName()))
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
  
    // Trova i membri del cast e della troupe per nome
    @GetMapping
    public ResponseEntity<List<CrewsDTO>> getAllCrews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "30") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String sort) {

        Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size);

        List<CrewsDTO> dtos;
        if (search != null && !search.isEmpty()) {
            Page<Crews> results = crewsRepository.findByNameContainingIgnoreCase(search, pageable);
            dtos = results.getContent().stream()
                .map(c -> new CrewsDTO(c.getId(), c.getRole(), c.getName()))
                .collect(Collectors.toList());
        } else {
            Page<Crews> crewsPage = crewsRepository.findAll(pageable);
            dtos = crewsPage.getContent().stream()
                .map(c -> new CrewsDTO(c.getId(), c.getRole(), c.getName()))
                .collect(Collectors.toList());
        }

        // Distinct per nome+ruolo
        List<CrewsDTO> distinctDtos = dtos.stream()
            .collect(Collectors.toMap(
                c -> c.getName() + "|" + c.getRole(),
                c -> c,
                (c1, c2) -> c1
            ))
            .values()
            .stream()
            .collect(Collectors.toList());

        return ResponseEntity.ok(distinctDtos);
    }

    // Trova tutti i ruoli di una persona in tutti i film
    @GetMapping("/by-name/{name}")
    public ResponseEntity<List<CrewsDTO>> getCrewsByName(@PathVariable String name) {
        List<Crews> crews = crewsRepository.findByNameIgnoreCase(name);
        List<CrewsDTO> dtos = crews.stream()
            .map(c -> new CrewsDTO(c.getId(), c.getRole(), c.getName()))
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/filter")
    public ResponseEntity<?> getCrewsByFilters(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "30") int size,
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

        Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size, sortObj);

        Page<Object[]> crewsPage = crewsRepository.findByFiltersWithMovieName(name, role, movieName, pageable);

        List<CrewsDTO> dtos = crewsPage.getContent().stream()
                .map(row -> new CrewsDTO(
                    (Long) row[0],  // id
                    (String) row[2], // role (corretto)
                    (String) row[1], // name (corretto)
                    (String) row[3]  // movieName
                ))
                .collect(Collectors.toList());

        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("crews", dtos);
        response.put("totalPages", crewsPage.getTotalPages());
        response.put("currentPage", crewsPage.getNumber());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/roles")
    public ResponseEntity<List<String>> getDistinctRoles() {
        List<String> roles = crewsRepository.findDistinctRoles();
        return ResponseEntity.ok(roles);
    }

}