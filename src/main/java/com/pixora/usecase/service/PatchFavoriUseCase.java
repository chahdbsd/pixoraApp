package com.pixora.usecase.service;

import com.pixora.domain.entities.Favori;
import com.pixora.domain.repository.FavoriRepository;
import com.pixora.domain.exception.NotFoundException;

public class PatchFavoriUseCase {

    private final FavoriRepository repository;

    public PatchFavoriUseCase(FavoriRepository repository) {
        this.repository = repository;
    }

    public Favori execute(Long id, Long userId, Long photoId) {

        Favori favori = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Favori non trouvé"));

        if (userId != null) {
            favori.setUserId(userId);
        }
        if (photoId != null) {
            favori.setPhotoId(photoId);
        }

        return repository.save(favori);
    }
}
