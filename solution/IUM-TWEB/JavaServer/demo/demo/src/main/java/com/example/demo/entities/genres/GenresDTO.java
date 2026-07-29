package com.example.demo.entities.genres;

public class GenresDTO {
    
    private Long id;
    private String genre;

    // Constructor
    public GenresDTO(Long id, String genre) {
        this.id = id;
        this.genre = genre;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
