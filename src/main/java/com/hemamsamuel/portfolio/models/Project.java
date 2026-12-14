package com.hemamsamuel.portfolio.models;

public class Project {

    private String name;
    private String description;
    private String tech;
    private String link;

    public Project(String name, String description, String tech, String link) {
        this.name = name;
        this.description = description;
        this.tech = tech;
        this.link = link;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getTech() {
        return tech;
    }

    public String getLink() {
        return link;
    }
}