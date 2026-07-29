package com.example.demo.entities.crews;

public class CrewsDTO {

    private Long id;
    private String role;
    private String name;
    private String movieName;

    // Constructor
    public CrewsDTO(Long id, String role, String name, String movieName) {
        this.id = id;
        this.role = role;
        this.name = name;
        this.movieName = movieName;
    }

    public CrewsDTO(Long id, String role, String name) {
        this.id = id;
        this.role = role;
        this.name = name;
        this.movieName = null; // Imposta il nome del film come null di default
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }
}