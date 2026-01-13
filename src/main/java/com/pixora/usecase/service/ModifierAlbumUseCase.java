package com.pixora.usecase.service;

import com.pixora.domain.entities.Album;
import com.pixora.domain.repository.AlbumRepository;
import com.pixora.domain.exception.NotFoundException;

public class ModifierAlbumUseCase {

    private final AlbumRepository repository;

    public ModifierAlbumUseCase(AlbumRepository repository) {
        this.repository = repository;
    }

    /**
     * Modification "complète" de l'album (PUT).
     * Les règles métier à adapter selon ton besoin :
     * - l'album doit exister
     * - ownerUserId et titre sont obligatoires pour une mise à jour complète
     */
    public Album execute(Long id, Long ownerUserId, String titre) {

        Album album = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Album non trouvé"));

        if (ownerUserId == null || titre == null || titre.isBlank()) {
            throw new IllegalArgumentException("ownerUserId et titre sont obligatoires pour la modification");
        }

        album.setOwnerUserId(ownerUserId);
        album.setTitre(titre);

        return repository.save(album);
    }
}
