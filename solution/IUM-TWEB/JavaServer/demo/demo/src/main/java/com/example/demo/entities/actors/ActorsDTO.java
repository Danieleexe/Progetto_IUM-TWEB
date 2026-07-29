package com.example.demo.entities.actors;

public class ActorsDTO {

    private Long id;
    private String name;
    private String role;
    private String movieName;

    // Constructor
    public ActorsDTO(Long id, String name, String role, String movieName) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.movieName = movieName;
    }

    public ActorsDTO(Long id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.movieName = null; // Imposta il nome del film come null di default
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }
}