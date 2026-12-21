package org.hadaka.web;

public record Anime(Long id, String name) {
    // JSP EL reads JavaBean getters
    public Long getId() { return id; }
    public String getName() { return name; }
}
