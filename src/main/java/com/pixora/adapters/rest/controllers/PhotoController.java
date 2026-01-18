package com.pixora.adapters.rest.controllers;

import com.pixora.usecase.dto.PhotoDTO;
import com.pixora.usecase.mapper.PhotoUseCaseMapper;
import com.pixora.usecase.service.ImporterPhotoUseCase;
import com.pixora.usecase.service.RechercherPhotosUseCase;
import com.pixora.usecase.service.SupprimerPhotoUseCase;
import com.pixora.usecase.service.ModifierPhotoUseCase;
import com.pixora.usecase.service.PatchPhotoUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/photos")
public class PhotoController {

    private final ImporterPhotoUseCase importerPhotoUseCase;
    private final RechercherPhotosUseCase rechercherPhotosUseCase;
    private final SupprimerPhotoUseCase supprimerPhotoUseCase;
    private final ModifierPhotoUseCase modifier;
    private final PatchPhotoUseCase patcher;
    private final PhotoUseCaseMapper mapper;

    public PhotoController(
            ImporterPhotoUseCase importerPhotoUseCase,
            RechercherPhotosUseCase rechercherPhotosUseCase,
            SupprimerPhotoUseCase supprimerPhotoUseCase,
            ModifierPhotoUseCase modifier,
            PatchPhotoUseCase patcher,
            PhotoUseCaseMapper mapper
    ) {
        this.importerPhotoUseCase = importerPhotoUseCase;
        this.rechercherPhotosUseCase = rechercherPhotosUseCase;
        this.supprimerPhotoUseCase = supprimerPhotoUseCase;
        this.modifier = modifier;
        this.patcher = patcher;
        this.mapper = mapper;
    }

    @Operation(
            summary = "Importer une photo",
            description = "Ajoute une nouvelle photo dans un album pour un utilisateur donné."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Photo importée",
                    content = @Content(schema = @Schema(implementation = PhotoDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides (URL ou identifiants)"),
            @ApiResponse(responseCode = "404", description = "Album ou utilisateur introuvable")
    })
    @PostMapping
    public PhotoDTO upload(
            @Parameter(description = "Identifiant de l'album qui contient la photo", required = true)
            @RequestParam Long albumId,
            @Parameter(description = "Identifiant de l'utilisateur qui importe la photo", required = true)
            @RequestParam Long uploaderUserId,
            @Parameter(description = "URL de la photo stockée", required = true)
            @RequestParam String url) {
        return mapper.toDTO(
                importerPhotoUseCase.execute(albumId, uploaderUserId, url)
        );
    }

    @Operation(
            summary = "Lister les photos d’un album",
            description = "Retourne toutes les photos appartenant à un album."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des photos renvoyée",
                    content = @Content(schema = @Schema(implementation = PhotoDTO.class))),
            @ApiResponse(responseCode = "404", description = "Album introuvable")
    })
    @GetMapping
    public List<PhotoDTO> list(
            @Parameter(description = "Identifiant de l'album", required = true)
            @RequestParam Long albumId) {
        return rechercherPhotosUseCase.execute(albumId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Operation(
            summary = "Supprimer une photo",
            description = "Supprime une photo existante par son identifiant."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Photo supprimée"),
            @ApiResponse(responseCode = "404", description = "Photo introuvable")
    })
    @DeleteMapping("/{id}")
    public void delete(
            @Parameter(description = "Identifiant de la photo à supprimer", required = true)
            @PathVariable Long id) {
        supprimerPhotoUseCase.execute(id);
    }

    @Operation(
            summary = "Remplacer une photo",
            description = "Remplace complètement les informations d’une photo."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Photo mise à jour",
                    content = @Content(schema = @Schema(implementation = PhotoDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Photo, album ou utilisateur introuvable")
    })
    @PutMapping("/{id}")
    public PhotoDTO put(
            @Parameter(description = "Identifiant de la photo", required = true)
            @PathVariable Long id,
            @Parameter(description = "Identifiant de l'album", required = true)
            @RequestParam Long albumId,
            @Parameter(description = "Identifiant de l'uploader", required = true)
            @RequestParam Long uploaderUserId,
            @Parameter(description = "Nouvelle URL de la photo", required = true)
            @RequestParam String url
    ) {
        return mapper.toDTO(
                modifier.execute(id, albumId, uploaderUserId, url)
        );
    }

    @Operation(
            summary = "Modifier partiellement une photo",
            description = "Met à jour partiellement une photo (album, uploader et/ou URL)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Photo mise à jour",
                    content = @Content(schema = @Schema(implementation = PhotoDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Photo introuvable")
    })
    @PatchMapping("/{id}")
    public PhotoDTO patch(
            @Parameter(description = "Identifiant de la photo", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouvel identifiant d'album", required = false)
            @RequestParam(required = false) Long albumId,
            @Parameter(description = "Nouvel identifiant d'uploader", required = false)
            @RequestParam(required = false) Long uploaderUserId,
            @Parameter(description = "Nouvelle URL de la photo", required = false)
            @RequestParam(required = false) String url
    ) {
        return mapper.toDTO(
                patcher.execute(id, albumId, uploaderUserId, url)
        );
    }
}
