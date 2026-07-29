package com.example.demo.entities.themes;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@IdClass(ThemesId.class)
@Table(name = "themes")
public class Themes {

    @Id
    private Long id;

    @Id
    private String theme;

    public Themes() {}

    public Themes(Long id, String theme) {
        this.id = id;
        this.theme = theme;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }
}