package com.pixora.adapters.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.Instant;

// Entité JPA qui représente la table photos
@Entity
@Table(name = "photos")
public class PhotoEntity {

    // Clé primaire de la photo
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Id de l'album auquel la photo appartient
    private Long albumId;

    // Id de l'utilisateur qui a uploadé la photo
    private Long uploaderUserId;

    // URL de la photo stockée (par ex. dans un storage)
    private String url;

    // Date d'upload de la photo
    private Instant uploadedAt;

    // Constructeur vide requis par JPA
    public PhotoEntity() {}

    // Getters
    public Long getId() { return id; }
    public Long getAlbumId() { return albumId; }
    public Long getUploaderUserId() { return uploaderUserId; }
    public String getUrl() { return url; }
    public Instant getUploadedAt() { return uploadedAt; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setAlbumId(Long albumId) { this.albumId = albumId; }
    public void setUploaderUserId(Long uploaderUserId) { this.uploaderUserId = uploaderUserId; }
    public void setUrl(String url) { this.url = url; }
    public void setUploadedAt(Instant uploadedAt) { this.uploadedAt = uploadedAt; }
}
