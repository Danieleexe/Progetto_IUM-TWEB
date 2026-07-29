package com.example.demo.entities.posters;

import java.io.Serializable;
import java.util.Objects;

public class PostersId implements Serializable {

    private Long id;
    private Integer dummy;

    public PostersId() {}

    public PostersId(Long id, Integer dummy) {
        this.id = id;
        this.dummy = dummy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PostersId)) return false;
        PostersId that = (PostersId) o;
        return Objects.equals(id, that.id) &&
               Objects.equals(dummy, that.dummy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dummy);
    }
}