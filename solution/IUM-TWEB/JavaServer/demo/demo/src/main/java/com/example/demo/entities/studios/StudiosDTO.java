package com.example.demo.entities.studios;

public class StudiosDTO {
    private Long id;
    private String studio;

    public StudiosDTO(Long id, String studio) {
        this.id = id;
        this.studio = studio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudio() { return studio; }
    public void setStudio(String studio) { this.studio = studio; }
}