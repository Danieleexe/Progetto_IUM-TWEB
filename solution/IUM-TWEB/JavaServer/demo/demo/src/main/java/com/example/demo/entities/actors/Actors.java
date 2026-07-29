package com.example.demo.entities.actors;

import jakarta.persistence.Column;
import jakarta.persistence.Entity; // Import dell'entità Movies
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "actors")
@IdClass(ActorsId.class)
public class Actors {

    @Id
    private Integer dummy;

    @Id
    private String name;

    private String role;
    
    @Column(name = "id") // <-- corrisponde alla colonna "id" del CSV (movie id)
    private Long id;

    // Getters and Setters
     public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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


}