package com.pixora.adapters.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.Instant;

// Entité JPA qui représente la table "albums
@Entity
@Table(name = "albums")
public class AlbumEntity {

    // Clé primaire de l'album
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Id de l'utilisateur propriétaire de l'album
    private Long ownerUserId;

    // Titre
    private String titre;

    // Date de création
    private Instant createdAt;

    // Constructeur vide requis par JPA
    public AlbumEntity() {}

    // Getters
    public Long getId() { return id; }
    public Long getOwnerUserId() { return ownerUserId; }
    public String getTitre() { return titre; }
    public Instant getCreatedAt() { return createdAt; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setOwnerUserId(Long ownerUserId) { this.ownerUserId = ownerUserId; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
