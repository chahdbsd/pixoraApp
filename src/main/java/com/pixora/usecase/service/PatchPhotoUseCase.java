package com.pixora.usecase.service;

import com.pixora.domain.entities.Photo;
import com.pixora.domain.repository.PhotoRepository;
import com.pixora.domain.exception.BadRequestException;
import com.pixora.domain.exception.NotFoundException;


public class PatchPhotoUseCase {

    private final PhotoRepository repository;

    public PatchPhotoUseCase(PhotoRepository repository) {
        this.repository = repository;
    }

    public Photo execute(Long id,
                         Long albumId,
                         Long uploaderUserId,
                         String url) {

        Photo photo = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Photo non trouvée"));

        if (albumId != null) {
            photo.setAlbumId(albumId);
        }
        if (uploaderUserId != null) {
            photo.setUploaderUserId(uploaderUserId);
        }
        if (url != null) {
            if (url.isBlank()) {
                throw new BadRequestException("url ne peut pas être vide");
            }
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                throw new BadRequestException("url doit être une URL valide");
            }
            photo.setUrl(url);
        }

        return repository.save(photo);
    }
}
