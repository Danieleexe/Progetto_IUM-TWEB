package com.example.demo.entities.oscars;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.List;

@Service
public class OscarsService {

    @Autowired
    private OscarRepository oscarsRepository;

    public Page<OscarsDTO> getOscarsPage(Pageable pageable, Integer yearFilm, String actorName, String movieName, String category, Boolean winner) {
        return oscarsRepository.findByFilters(yearFilm, actorName, movieName, category, winner, pageable)
            .map(row -> new OscarsDTO(
                (Integer) row[1],  // yearFilm
                (String) row[5],   // actorName (name)
                (String) row[6],   // movieName (film)
                (Long) row[0],     // id
                (Boolean) row[7],  // winner
                (Integer) row[2],  // yearCeremony
                (Integer) row[3],  // ceremony
                (String) row[4]    // category
            ));
    }

    public OscarsDTO getOscarById(Long id) {
        Optional<Oscars> oscar = oscarsRepository.findOscarById(id);
        return oscar.map(this::convertToDTO).orElse(null);
    }

    private OscarsDTO convertToDTO(Oscars oscar) {
        return new OscarsDTO(
                oscar.getYearFilm(),
                oscar.getName(),
                oscar.getFilm(),
                null, // movieId non necessario
                oscar.getWinner(),
                oscar.getYearCeremony(),
                oscar.getCeremony(),
                oscar.getCategory()
        );
    }

    public List<String> getDistinctCategories() {
        return oscarsRepository.findDistinctCategories();
    }
}