package com.example.demo.entities.themes;

import java.io.Serializable;
import java.util.Objects;

public class ThemesId implements Serializable {
    private Long id;
    private String theme;

    public ThemesId() {}

    public ThemesId(Long id, String theme) {
        this.id = id;
        this.theme = theme;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ThemesId)) return false;
        ThemesId that = (ThemesId) o;
        return Objects.equals(id, that.id) && Objects.equals(theme, that.theme);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, theme);
    }
}