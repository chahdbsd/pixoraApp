package com.pixora.usecase.service;

import com.pixora.domain.entities.Utilisateur;
import com.pixora.domain.repository.UtilisateurRepository;
import com.pixora.domain.exception.BadRequestException;
import com.pixora.domain.exception.NotFoundException;


public class PatchUtilisateurUseCase {

    private final UtilisateurRepository repo;

    public PatchUtilisateurUseCase(UtilisateurRepository repo) {
        this.repo = repo;
    }

    public Utilisateur execute(Long id, String email, String nom) {

        Utilisateur existant = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable"));

        if (email != null) {
            if (email.isBlank() || !email.contains("@")) {
                throw new BadRequestException("email invalide");
            }
            // si tu ajoutes un setter plus tard, tu pourras faire existant.setEmail(email);
            existant = new Utilisateur(existant.getId(), email, nom != null ? nom : existant.getNom());
            return repo.save(existant);
        }

        if (nom != null) {
            if (nom.isBlank()) {
                throw new BadRequestException("nom ne peut pas être vide");
            }
            existant = new Utilisateur(existant.getId(),
                    existant.getEmail(),
                    nom);
        }

        return repo.save(existant);
    }
}
