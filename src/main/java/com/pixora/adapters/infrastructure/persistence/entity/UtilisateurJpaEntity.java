package com.pixora.adapters.infrastructure.persistence.entities;

import jakarta.persistence.*;

// Entité JPA qui représente la table "utilisateurs"
@Entity
@Table(name = "utilisateurs")
public class UtilisateurJpaEntity {

    // Clé primaire de l'utilisateur
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Email de l'utilisateur
    private String email;

    // Nom de l'utilisateur
    private String nom;

    // Getters
    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getNom() { return nom; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setEmail(String email) { this.email = email; }
    public void setNom(String nom) { this.nom = nom; }
}
