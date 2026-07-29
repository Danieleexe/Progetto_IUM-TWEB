package com.example.demo.entities.releases;

import java.io.Serializable;
import java.util.Objects;

public class ReleasesId implements Serializable {
    private Long id;
    private Integer dummy;

    public ReleasesId() {}

    public ReleasesId(Long id, Integer dummy) {
        this.id = id;
        this.dummy = dummy;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getDummy() { return dummy; }
    public void setDummy(Integer dummy) { this.dummy = dummy; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ReleasesId)) return false;
        ReleasesId that = (ReleasesId) o;
        return Objects.equals(id, that.id) && Objects.equals(dummy, that.dummy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dummy);
    }
}