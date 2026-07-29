package com.example.demo.entities.crews;

import java.io.Serializable;
import java.util.Objects;

public class crewsId implements Serializable {
    private Integer dummy;
    private Long id;

    public crewsId() {}

    public crewsId(Integer dummy, Long id) {
        this.dummy = dummy;
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof crewsId)) return false;
        crewsId that = (crewsId) o;
        return Objects.equals(dummy, that.dummy) &&
               Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dummy, id);
    }
}