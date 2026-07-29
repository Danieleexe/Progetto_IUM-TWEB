package com.example.demo.entities.crews;

import java.io.Serializable;
import java.util.Objects;

public class CrewsId implements Serializable {

    private Integer dummy;
    private Long id;

    // Getters, Setters, equals, and hashCode
    public Integer getDummy() {
        return dummy;
    }

    public void setDummy(Integer dummy) {
        this.dummy = dummy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CrewsId crewsId = (CrewsId) o;
        return Objects.equals(dummy, crewsId.dummy) && Objects.equals(id, crewsId.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dummy, id);
    }
}