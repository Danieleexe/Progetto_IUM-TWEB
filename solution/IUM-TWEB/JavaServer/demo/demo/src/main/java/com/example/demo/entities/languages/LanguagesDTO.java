package com.example.demo.entities.languages;

public class LanguagesDTO {
    
    private Long id;
    private Integer dummy;
    private String language;
    private String type;

    public LanguagesDTO() {}

    public LanguagesDTO(Long id, Integer dummy, String language, String type) {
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
