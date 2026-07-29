package com.example.demo.entities.genres;

import java.io.Serializable;
import java.util.Objects;

public  class GenresId implements Serializable {
    private Long id;
    private String genre;

    public GenresId() {}

    public GenresId(Long id, String genre) {
        this.id = id;
        this.genre = genre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GenresId)) return false;
        GenresId that = (GenresId) o;
        return id.equals(that.id) && genre.equals(that.genre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, genre);
    }
    
}
