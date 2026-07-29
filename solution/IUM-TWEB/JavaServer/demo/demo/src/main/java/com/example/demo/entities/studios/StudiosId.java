package com.example.demo.entities.studios;

import java.io.Serializable;
import java.util.Objects;

public class StudiosId implements Serializable {
    private Long id;
    private String studio;

    public StudiosId() {}

    public StudiosId(Long id, String studio) {
        this.id = id;
        this.studio = studio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudio() { return studio; }
    public void setStudio(String studio) { this.studio = studio; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StudiosId)) return false;
        StudiosId that = (StudiosId) o;
        return Objects.equals(id, that.id) && Objects.equals(studio, that.studio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, studio);
    }
}