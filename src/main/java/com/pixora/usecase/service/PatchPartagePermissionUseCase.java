package com.pixora.usecase.service;

import com.pixora.domain.entities.PartagePermission;
import com.pixora.domain.repository.PartagePermissionRepository;
import com.pixora.domain.exception.BadRequestException;
import com.pixora.domain.exception.NotFoundException;


public class PatchPartagePermissionUseCase {

    private final PartagePermissionRepository repository;

    public PatchPartagePermissionUseCase(PartagePermissionRepository repository) {
        this.repository = repository;
    }

    public PartagePermission execute(Long id,
                                     Long albumId,
                                     Long grantedToUserId,
                                     String permission) {

        PartagePermission partage = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("PartagePermission non trouvé"));

        if (albumId != null) {
            partage.setAlbumId(albumId);
        }
        if (grantedToUserId != null) {
            partage.setGrantedToUserId(grantedToUserId);
        }
        if (permission != null) {
            if (!"READ".equalsIgnoreCase(permission) && !"WRITE".equalsIgnoreCase(permission)) {
                throw new BadRequestException("permission doit être READ ou WRITE");
            }
            partage.setPermission(permission.toUpperCase());
        }

        return repository.save(partage);
    }
}
