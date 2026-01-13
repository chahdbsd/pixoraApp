package com.pixora.usecase.service;

import com.pixora.domain.entities.Favori;
import com.pixora.domain.repository.FavoriRepository;
import com.pixora.domain.exception.NotFoundException;

public class ModifierFavoriUseCase {

    private final FavoriRepository repository;

    public ModifierFavoriUseCase(FavoriRepository repository) {
        this.repository = repository;
    }

    public Favori execute(Long id, Long userId, Long photoId) {

        Favori favori = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Favori non trouvé"));

        if (userId == null || photoId == null) {
            throw new IllegalArgumentException("userId et photoId sont obligatoires pour la modification");
        }

        favori.setUserId(userId);
        favori.setPhotoId(photoId);

        return repository.save(favori);
    }
}
