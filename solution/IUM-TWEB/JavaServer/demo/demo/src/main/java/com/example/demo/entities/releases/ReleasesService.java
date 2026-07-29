package com.example.demo.entities.releases;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReleasesService {

    @Autowired
    private ReleasesRepository releasesRepository;

    public List<ReleasesDTO> getReleasesByMovie(Long id) {
        List<Releases> releases = releasesRepository.findByMovieId(id);
        return releases.stream()
                .map(r -> new ReleasesDTO(
                        r.getId(),
                        r.getDummy(),
                        r.getCountry(),
                        r.getDate(),
                        r.getType(),
                        r.getRating()))
                .collect(Collectors.toList());
    }
}