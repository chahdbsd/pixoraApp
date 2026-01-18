package com.pixora.domain.entities;

import java.time.Instant;

// Entité qui représente un album dans le métier
public class Album {

    private Long id;

    private Long ownerUserId;

    private String titre;

    private Instant createdAt;

    // Constructeur
    public Album(Long id, Long ownerUserId, String titre, Instant createdAt) {
        this.id = id;
        this.ownerUserId = ownerUserId;
        this.titre = titre;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Long getOwnerUserId() { return ownerUserId; }
    public String getTitre() { return titre; }
    public Instant getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setOwnerUserId(Long ownerUserId) { this.ownerUserId = ownerUserId; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

}
