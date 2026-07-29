package com.example.demo.entities.languages;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@IdClass(LanguagesId.class)
@Table(name = "languages")
public class Languages {

    @Id
    private Long id;

    @Id
    private Integer dummy;

    private String language;

    private String type;

    public Languages() {}

    public Languages(Long id, Integer dummy, String language, String type) {
        this.id = id;
        this.dummy = dummy;
        this.language = language;
        this.type = type;
    }

    // getter e setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getDummy() { return dummy; }
    public void setDummy(Integer dummy) { this.dummy = dummy; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}