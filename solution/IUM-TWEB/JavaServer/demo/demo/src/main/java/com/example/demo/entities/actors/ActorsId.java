package com.example.demo.entities.actors;

import java.io.Serializable;
import java.util.Objects;

public class ActorsId implements Serializable {
    private Integer dummy;
    private String name;

    public ActorsId() {}

    public ActorsId(Integer dummy, String name) {
        this.dummy = dummy;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ActorsId)) return false;
        ActorsId that = (ActorsId) o;
        return Objects.equals(dummy, that.dummy) &&
               Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dummy, name);
    }
}