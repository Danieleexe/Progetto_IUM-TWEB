package com.example.demo.entities.movies;

public class MoviesDTO {

    private Long id;
    private String name;
    private String date;
    private String description;
    private Integer minute;
    private Double rating;

    // Costruttore completo
    public MoviesDTO(Long id, String name, String date, String description, Integer minute, Double rating) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.description = description;
        this.minute = minute;
        this.rating = rating;
    }

    // Getter e Setter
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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getMinute() {
        return minute;
    }

    public void setMinute(Integer minute) {
        this.minute = minute;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }
}