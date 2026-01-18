package com.pixora.domain.entities;

// Entité de domaine qui représente un tag (étiquette) associé aux photos/albums
public class Tag {

    // Identifiant du tag dans le domaine
    private Long id;

    // Libellé du tag
    private String label;

    // Constructeur avec id et label (par ex. quand le tag existe déjà en base)
    public Tag(Long id, String label) {
        this.id = id;
        this.label = label;
    }

    // Constructeur sans id (par ex. pour créer un nouveau tag côté domaine)
    public Tag(String label) {
        this.label = label;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}
