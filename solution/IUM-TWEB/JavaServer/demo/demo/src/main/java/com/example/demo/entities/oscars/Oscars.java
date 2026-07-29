package com.example.demo.entities.oscars;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "oscars")
public class Oscars implements Serializable {

    @Id
    private Long id;

    @Column(name = "year_film")
    private Integer yearFilm;

    @Column(name = "year_ceremony")
    private Integer yearCeremony;

 
    private Integer ceremony;

 
    private String category;

  
    private String name;


    private String film;


    private Boolean winner;

    // Getters e Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getYearFilm() { return yearFilm; }
    public void setYearFilm(Integer yearFilm) { this.yearFilm = yearFilm; }

    public Integer getYearCeremony() { return yearCeremony; }
    public void setYearCeremony(Integer yearCeremony) { this.yearCeremony = yearCeremony; }

    public Integer getCeremony() { return ceremony; }
    public void setCeremony(Integer ceremony) { this.ceremony = ceremony; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFilm() { return film; }
    public void setFilm(String film) { this.film = film; }

    public Boolean getWinner() { return winner; }
    public void setWinner(Boolean winner) { this.winner = winner; }
}