package com.example.demo.entities.posters;

public class PostersDTO {

    private Long id;
    private String link;

    // Constructor
    public PostersDTO(Long id, String link) {
        this.id = id;
        this.link = link;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
}