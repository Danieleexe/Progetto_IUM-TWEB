package com.example.demo.entities.studios;

import jakarta.persistence.*;

@Entity
@IdClass(StudiosId.class)
@Table(name = "studios")
public class Studios {

    @Id
    private Long id;

    @Id
    private String studio;

    public Studios() {}

    public Studios(Long id, String studio) {
        this.id = id;
        this.studio = studio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudio() { return studio; }
    public void setStudio(String studio) { this.studio = studio; }
}