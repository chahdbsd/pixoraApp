package com.pixora.adapters.rest.controllers;

import com.pixora.usecase.dto.PartagePermissionDTO;
import com.pixora.usecase.mapper.PartagePermissionUseCaseMapper;
import com.pixora.usecase.service.PartagerAlbumUseCase;
import com.pixora.usecase.service.ListerPartagesAlbumUseCase;
import com.pixora.usecase.service.RetirerPartageUseCase;
import com.pixora.usecase.service.ModifierPartagePermissionUseCase;
import com.pixora.usecase.service.PatchPartagePermissionUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(
            summary = "Partager un album",
            description = "Crée un partage d’album avec un utilisateur et un niveau de permission (lecture, écriture, etc.)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Partage créé",
                    content = @Content(schema = @Schema(implementation = PartagePermissionDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Album ou utilisateur introuvable"),
            @ApiResponse(responseCode = "409", description = "Partage déjà existant pour cet utilisateur et cet album")
    })
    @PostMapping
    public PartagePermissionDTO partager(
            @Parameter(description = "Identifiant de l'album à partager", required = true)
            @RequestParam Long albumId,
            @Parameter(description = "Identifiant de l'utilisateur avec qui partager", required = true)
            @RequestParam Long userId,
            @Parameter(description = "Type de permission (ex: READ, WRITE)", required = true)
            @RequestParam String permission
    ) {
        return mapper.toDTO(
                partager.execute(albumId, userId, permission)
        );
    }

    @Operation(
            summary = "Lister les partages d’un album",
            description = "Retourne toutes les permissions de partage associées à un album."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des partages renvoyée",
                    content = @Content(schema = @Schema(implementation = PartagePermissionDTO.class))),
            @ApiResponse(responseCode = "404", description = "Album introuvable")
    })
    @GetMapping
    public List<PartagePermissionDTO> list(
            @Parameter(description = "Identifiant de l'album", required = true)
            @RequestParam Long albumId) {
        return lister.execute(albumId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Operation(
            summary = "Supprimer un partage",
            description = "Supprime une permission de partage existante."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Partage supprimé"),
            @ApiResponse(responseCode = "404", description = "Partage introuvable")
    })
    @DeleteMapping("/{id}")
    public void delete(
            @Parameter(description = "Identifiant du partage à supprimer", required = true)
            @PathVariable Long id) {
        retirer.execute(id);
    }

    @Operation(
            summary = "Remplacer un partage",
            description = "Remplace complètement les informations d’un partage (album, utilisateur, permission)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Partage mis à jour",
                    content = @Content(schema = @Schema(implementation = PartagePermissionDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Partage, album ou utilisateur introuvable")
    })
    @PutMapping("/{id}")
    public PartagePermissionDTO put(
            @Parameter(description = "Identifiant du partage", required = true)
            @PathVariable Long id,
            @Parameter(description = "Identifiant de l'album", required = true)
            @RequestParam Long albumId,
            @Parameter(description = "Identifiant de l'utilisateur", required = true)
            @RequestParam Long userId,
            @Parameter(description = "Permission (ex: READ, WRITE)", required = true)
            @RequestParam String permission
    ) {
        return mapper.toDTO(
                modifier.execute(id, albumId, userId, permission)
        );
    }

    @Operation(
            summary = "Modifier partiellement un partage",
            description = "Met à jour partiellement un partage (album, utilisateur et/ou permission)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Partage mis à jour",
                    content = @Content(schema = @Schema(implementation = PartagePermissionDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Partage introuvable")
    })
    @PatchMapping("/{id}")
    public PartagePermissionDTO patch(
            @Parameter(description = "Identifiant du partage", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouvel identifiant d'album", required = false)
            @RequestParam(required = false) Long albumId,
            @Parameter(description = "Nouvel identifiant d'utilisateur", required = false)
            @RequestParam(required = false) Long userId,
            @Parameter(description = "Nouvelle permission", required = false)
            @RequestParam(required = false) String permission
    ) {
        return mapper.toDTO(
                patcher.execute(id, albumId, userId, permission)
        );
    }
}
