package com.example.demo.entities.releases;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@IdClass(ReleasesId.class)
@Table(name = "releases")
public class Releases {

    @Id
    private Long id;

    @Id
    private Integer dummy;

    private String country;
    private LocalDate date;
    private String type;
    private String rating;

    public Releases() {}

    public Releases(Long id, Integer dummy, String country, LocalDate date, String type, String rating) {
        this.id = id;
        this.dummy = dummy;
        this.country = country;
        this.date = date;
        this.type = type;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getDummy() { return dummy; }
    public void setDummy(Integer dummy) { this.dummy = dummy; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }
}