package com.pixora.adapters.rest.controllers;

import com.pixora.usecase.dto.PartagePermissionDTO;
import com.pixora.usecase.mapper.PartagePermissionUseCaseMapper;
import com.pixora.usecase.service.PartagerAlbumUseCase;
import com.pixora.usecase.service.ListerPartagesAlbumUseCase;
import com.pixora.usecase.service.RetirerPartageUseCase;
import com.pixora.usecase.service.ModifierPartagePermissionUseCase;
import com.pixora.usecase.service.PatchPartagePermissionUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/partages")
public class PartagePermissionController {

    private final PartagerAlbumUseCase partager;
    private final ListerPartagesAlbumUseCase lister;
    private final RetirerPartageUseCase retirer;
    private final ModifierPartagePermissionUseCase modifier;
    private final PatchPartagePermissionUseCase patcher;
    private final PartagePermissionUseCaseMapper mapper;

    public PartagePermissionController(
            PartagerAlbumUseCase partager,
            ListerPartagesAlbumUseCase lister,
            RetirerPartageUseCase retirer,
            ModifierPartagePermissionUseCase modifier,
            PatchPartagePermissionUseCase patcher,
            PartagePermissionUseCaseMapper mapper
    ) {
        this.partager = partager;
        this.lister = lister;
        this.retirer = retirer;
        this.modifier = modifier;
        this.patcher = patcher;
        this.mapper = mapper;
    }

    @PostMapping
    public PartagePermissionDTO partager(
            @RequestParam Long albumId,
            @RequestParam Long userId,
            @RequestParam String permission
    ) {
        return mapper.toDTO(
                partager.execute(albumId, userId, permission)
        );
    }

    @GetMapping
    public List<PartagePermissionDTO> list(@RequestParam Long albumId) {
        return lister.execute(albumId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        retirer.execute(id);
    }

    @PutMapping("/{id}")
    public PartagePermissionDTO put(
            @PathVariable Long id,
            @RequestParam Long albumId,
            @RequestParam Long userId,
            @RequestParam String permission
    ) {
        return mapper.toDTO(
                modifier.execute(id, albumId, userId, permission)
        );
    }

    @PatchMapping("/{id}")
    public PartagePermissionDTO patch(
            @PathVariable Long id,
            @RequestParam(required = false) Long albumId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String permission
    ) {
        return mapper.toDTO(
                patcher.execute(id, albumId, userId, permission)
        );
    }
}
