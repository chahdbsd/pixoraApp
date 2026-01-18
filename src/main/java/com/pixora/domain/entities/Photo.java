package com.pixora.domain.entities;

import java.time.Instant;

// Entité de domaine qui représente une photo dans l'application
public class Photo {

    // Identifiant de la photo dans le domaine
    private Long id;

    private Long albumId;

    private Long uploaderUserId;

    private String url;

    private Instant uploadedAt;

    // Constructeur pour créer une photo avec toutes ses informations
    public Photo(Long id, Long albumId, Long uploaderUserId, String url, Instant uploadedAt) {
        this.id = id;
        this.albumId = albumId;
        this.uploaderUserId = uploaderUserId;
        this.url = url;
        this.uploadedAt = uploadedAt;
    }

    public Long getId() { return id; }
    public Long getAlbumId() { return albumId; }
    public Long getUploaderUserId() { return uploaderUserId; }
    public String getUrl() { return url; }
    public Instant getUploadedAt() { return uploadedAt; }

    public void setId(Long id) { this.id = id; }
    public void setAlbumId(Long albumId) { this.albumId = albumId; }
    public void setUploaderUserId(Long uploaderUserId) { this.uploaderUserId = uploaderUserId; }
    public void setUrl(String url) { this.url = url; }
    public void setUploadedAt(Instant uploadedAt) { this.uploadedAt = uploadedAt; }
}
