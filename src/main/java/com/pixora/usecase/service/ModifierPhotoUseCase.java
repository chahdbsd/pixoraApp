package com.pixora.usecase.service;

import com.pixora.domain.entities.Photo;
import com.pixora.domain.repository.PhotoRepository;
import com.pixora.domain.exception.BadRequestException;
import com.pixora.domain.exception.NotFoundException;


public class ModifierPhotoUseCase {

    private final PhotoRepository repository;

    public ModifierPhotoUseCase(PhotoRepository repository) {
        this.repository = repository;
    }

    public Photo execute(Long id,
                         Long albumId,
                         Long uploaderUserId,
                         String url) {

        Photo photo = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Photo non trouvée"));

        if (albumId == null || uploaderUserId == null || url == null || url.isBlank()) {
            throw new BadRequestException("albumId, uploaderUserId et url sont obligatoires pour la modification");
        }

        // Ici tu peux ajouter une vraie validation d'URL si besoin
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            throw new BadRequestException("url doit être une URL valide");
        }

        photo.setAlbumId(albumId);
        photo.setUploaderUserId(uploaderUserId);
        photo.setUrl(url);

        return repository.save(photo);
    }
}
