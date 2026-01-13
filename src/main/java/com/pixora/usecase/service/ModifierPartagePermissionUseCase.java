package com.pixora.usecase.service;

import com.pixora.domain.entities.PartagePermission;
import com.pixora.domain.repository.PartagePermissionRepository;
import com.pixora.domain.exception.BadRequestException;
import com.pixora.domain.exception.NotFoundException;


public class ModifierPartagePermissionUseCase {

    private final PartagePermissionRepository repository;

    public ModifierPartagePermissionUseCase(PartagePermissionRepository repository) {
        this.repository = repository;
    }

    public PartagePermission execute(Long id,
                                     Long albumId,
                                     Long grantedToUserId,
                                     String permission) {

        PartagePermission partage = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("PartagePermission non trouvé"));

        if (albumId == null || grantedToUserId == null || permission == null) {
            throw new BadRequestException("albumId, grantedToUserId et permission sont obligatoires pour la modification");
        }

        if (!"READ".equalsIgnoreCase(permission) && !"WRITE".equalsIgnoreCase(permission)) {
            throw new BadRequestException("permission doit être READ ou WRITE");
        }

        partage.setAlbumId(albumId);
        partage.setGrantedToUserId(grantedToUserId);
        partage.setPermission(permission.toUpperCase());

        return repository.save(partage);
    }
}
