package com.example.demo.entities.oscars;

public class OscarsDTO {
    private Integer yearFilm;
    private String name;
    private String film;
    private Long id;
    private Boolean winner;
    private Integer yearCeremony;
    private Integer ceremony;
    private String category;

    public OscarsDTO() {}

    public OscarsDTO(Integer yearFilm, String name, String film, Long id, Boolean winner) {
        this.yearFilm = yearFilm;
        this.name = name;
        this.film = film;
        this.id = id;
        this.winner = winner;
    }

    public OscarsDTO(Integer yearFilm, String name, String film, Long id, Boolean winner, Integer yearCeremony, Integer ceremony, String category) {
        this.yearFilm = yearFilm;
        this.name = name;
        this.film = film;
        this.id = id;
        this.winner = winner;
        this.yearCeremony = yearCeremony;
        this.ceremony = ceremony;
        this.category = category;
    }

    // Getter e Setter
    public Integer getYearFilm() {
        return yearFilm;
    }

    public void setYearFilm(Integer yearFilm) {
        this.yearFilm = yearFilm;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFilm() {
        return film;
    }

    public void setFilm(String film) {
        this.film = film;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getWinner() {
        return winner;
    }

    public void setWinner(Boolean winner) {
        this.winner = winner;
    }

    public Integer getYearCeremony() {
        return yearCeremony;
    }

    public void setYearCeremony(Integer yearCeremony) {
        this.yearCeremony = yearCeremony;
    }

    public Integer getCeremony() {
        return ceremony;
    }

    public void setCeremony(Integer ceremony) {
        this.ceremony = ceremony;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}