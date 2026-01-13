package com.pixora.usecase.service;

import com.pixora.domain.entities.Utilisateur;
import com.pixora.domain.repository.UtilisateurRepository;
import com.pixora.domain.exception.BadRequestException;
import com.pixora.domain.exception.NotFoundException;


public class ModifierUtilisateurUseCase {

    private final UtilisateurRepository repo;

    public ModifierUtilisateurUseCase(UtilisateurRepository repo) {
        this.repo = repo;
    }

    public Utilisateur execute(Long id, String email, String nom) {

        Utilisateur existant = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable"));

        if (email == null || email.isBlank() || nom == null || nom.isBlank()) {
            throw new BadRequestException("email et nom sont obligatoires pour la modification");
        }

        if (!email.contains("@")) {
            throw new BadRequestException("email invalide");
        }

        Utilisateur updated = new Utilisateur(
                existant.getId(),
                email,
                nom
        );

        return repo.save(updated);
    }
}
