package com.example.demo.entities.languages;

import java.io.Serializable;
import java.util.Objects;

public class LanguagesId implements Serializable {
    private Long id;
    private Integer dummy;

    public LanguagesId() {}

    public LanguagesId(Long id, Integer dummy) {
        this.id = id;
        this.dummy = dummy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LanguagesId)) return false;
        LanguagesId that = (LanguagesId) o;
        return Objects.equals(id, that.id) && Objects.equals(dummy, that.dummy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dummy);
    }
}