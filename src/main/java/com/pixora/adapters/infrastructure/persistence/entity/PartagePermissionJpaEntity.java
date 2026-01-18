package com.pixora.adapters.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import java.time.Instant;

// Entité JPA qui représente la table album_partages
@Entity
@Table(name = "album_partages")
public class PartagePermissionJpaEntity {

    // Clé primaire du partage
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Id de l'album qui est partagé
    private Long albumId;

    // Id de l'utilisateur à qui on donne l'accès
    private Long grantedToUserId;

    // Type de permission lecture/écriture
    private String permission;

    // Date de création du partage
    private Instant createdAt;

    // Getters
    public Long getId() { return id; }
    public Long getAlbumId() { return albumId; }
    public Long getGrantedToUserId() { return grantedToUserId; }
    public String getPermission() { return permission; }
    public Instant getCreatedAt() { return createdAt; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setAlbumId(Long albumId) { this.albumId = albumId; }
    public void setGrantedToUserId(Long grantedToUserId) { this.grantedToUserId = grantedToUserId; }
    public void setPermission(String permission) { this.permission = permission; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
