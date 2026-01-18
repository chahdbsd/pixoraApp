package com.pixora.domain.entities;

// Entité de domaine qui représente un utilisateur de l'application
public class Utilisateur {

    // Identifiant de l'utilisateur dans le domaine
    private Long id;

    // Email de l'utilisateur
    private String email;

    // Nom de l'utilisateur
    private String nom;

    // Constructeur utilisé quand on connaît déjà l'id
    public Utilisateur(Long id, String email, String nom) {
        this.id = id;
        this.email = email;
        this.nom = nom;
    }

    // Constructeur pour créer un nouvel utilisateur côté domaine (sans id au début)
    public Utilisateur(String email, String nom) {
        this(null, email, nom);
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getNom() {
        return nom;
    }
}
