package com.pixora.adapters.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.Instant;

// Entité JPA qui représente la table "favoris"
@Entity
@Table(name = "favoris")
public class FavoriJpaEntity {

    // Clé primaire du favori
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Id de l'utilisateur qui a mis la photo en favori
    private Long userId;

    // Id de la photo marquée en favori
    private Long photoId;

    // Date de création du favori
    private Instant createdAt;

    // Getters
    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getPhotoId() {
        return photoId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setPhotoId(Long photoId) {
        this.photoId = photoId;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
