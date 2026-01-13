package com.pixora.usecase.service;

import com.pixora.domain.entities.Album;
import com.pixora.domain.repository.AlbumRepository;
import com.pixora.domain.exception.NotFoundException;

public class PatchAlbumUseCase {

    private final AlbumRepository repository;

    public PatchAlbumUseCase(AlbumRepository repository) {
        this.repository = repository;
    }

    public Album execute(Long id, Long ownerUserId, String titre) {

        Album album = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Album non trouvé"));

        if (ownerUserId != null) {
            album.setOwnerUserId(ownerUserId);
        }
        if (titre != null && !titre.isBlank()) {
            album.setTitre(titre);
        }

        return repository.save(album);
    }
}
