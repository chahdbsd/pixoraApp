package com.pixora.adapters.infrastructure.persistence.entity;

import jakarta.persistence.*;

// Entité JPA qui représente la table "tags"
@Entity
@Table(name = "tags")
public class TagJpaEntity {

    // Clé primaire du tag, générée automatiquement
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Libellé du tag (par ex. "vacances", "famille")
    private String label;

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
