package com.pixora.adapters.rest.controllers;

import com.pixora.usecase.dto.AlbumDTO;
import com.pixora.usecase.mapper.AlbumUseCaseMapper;
import com.pixora.usecase.service.CreerAlbumUseCase;
import com.pixora.usecase.service.ListerAlbumsUseCase;
import com.pixora.usecase.service.RecupererAlbumParIdUseCase;
import com.pixora.usecase.service.SupprimerAlbumUseCase;
import com.pixora.usecase.service.ModifierAlbumUseCase;
import com.pixora.usecase.service.PatchAlbumUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/albums")
public class AlbumController {

    private final CreerAlbumUseCase creerAlbumUseCase;
    private final ListerAlbumsUseCase listerAlbumsUseCase;
    private final RecupererAlbumParIdUseCase recupererAlbumParIdUseCase;
    private final SupprimerAlbumUseCase supprimerAlbumUseCase;
    private final ModifierAlbumUseCase modifier;
    private final PatchAlbumUseCase patcher;
    private final AlbumUseCaseMapper mapper;

    public AlbumController(
            CreerAlbumUseCase creerAlbumUseCase,
            ListerAlbumsUseCase listerAlbumsUseCase,
            RecupererAlbumParIdUseCase recupererAlbumParIdUseCase,
            SupprimerAlbumUseCase supprimerAlbumUseCase,
            ModifierAlbumUseCase modifier,
            PatchAlbumUseCase patcher,
            AlbumUseCaseMapper mapper
    ) {
        this.creerAlbumUseCase = creerAlbumUseCase;
        this.listerAlbumsUseCase = listerAlbumsUseCase;
        this.recupererAlbumParIdUseCase = recupererAlbumParIdUseCase;
        this.supprimerAlbumUseCase = supprimerAlbumUseCase;
        this.modifier = modifier;
        this.patcher = patcher;
        this.mapper = mapper;
    }

    @Operation(
            summary = "Créer un album",
            description = "Crée un nouvel album pour un utilisateur donné."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Album créé avec succès",
                    content = @Content(schema = @Schema(implementation = AlbumDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides (propriétaire ou titre manquant)"),
            @ApiResponse(responseCode = "404", description = "Utilisateur propriétaire introuvable")
    })
    @PostMapping
    public AlbumDTO create(
            @Parameter(description = "Identifiant du propriétaire de l'album", required = true)
            @RequestParam Long ownerUserId,
            @Parameter(description = "Titre de l'album", required = true)
            @RequestParam String titre
    ) {
        return mapper.toDTO(
                creerAlbumUseCase.execute(ownerUserId, titre)
        );
    }

    @Operation(
            summary = "Récupérer un album",
            description = "Récupère un album par son identifiant."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Album trouvé",
                    content = @Content(schema = @Schema(implementation = AlbumDTO.class))),
            @ApiResponse(responseCode = "404", description = "Album introuvable")
    })
    @GetMapping("/{id}")
    public AlbumDTO getById(
            @Parameter(description = "Identifiant de l'album", required = true)
            @PathVariable Long id) {
        return mapper.toDTO(
                recupererAlbumParIdUseCase.execute(id)
        );
    }

    @Operation(
            summary = "Lister les albums d’un utilisateur",
            description = "Retourne tous les albums appartenant à un utilisateur."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des albums renvoyée",
                    content = @Content(schema = @Schema(implementation = AlbumDTO.class))),
            @ApiResponse(responseCode = "404", description = "Utilisateur propriétaire introuvable")
    })
    @GetMapping
    public List<AlbumDTO> list(
            @Parameter(description = "Identifiant du propriétaire des albums", required = true)
            @RequestParam Long ownerUserId) {
        return listerAlbumsUseCase.execute(ownerUserId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Operation(
            summary = "Supprimer un album",
            description = "Supprime un album existant."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Album supprimé"),
            @ApiResponse(responseCode = "404", description = "Album introuvable")
    })
    @DeleteMapping("/{id}")
    public void delete(
            @Parameter(description = "Identifiant de l'album à supprimer", required = true)
            @PathVariable Long id) {
        supprimerAlbumUseCase.execute(id);
    }

    @Operation(
            summary = "Remplacer un album",
            description = "Remplace complètement les informations d'un album."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Album mis à jour",
                    content = @Content(schema = @Schema(implementation = AlbumDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Album ou utilisateur introuvable")
    })
    @PutMapping("/{id}")
    public AlbumDTO put(
            @Parameter(description = "Identifiant de l'album", required = true)
            @PathVariable Long id,
            @Parameter(description = "Identifiant du propriétaire", required = true)
            @RequestParam Long ownerUserId,
            @Parameter(description = "Nouveau titre de l'album", required = true)
            @RequestParam String titre
    ) {
        return mapper.toDTO(
                modifier.execute(id, ownerUserId, titre)
        );
    }

    @Operation(
            summary = "Modifier partiellement un album",
            description = "Met à jour partiellement un album (propriétaire et/ou titre)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Album mis à jour",
                    content = @Content(schema = @Schema(implementation = AlbumDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Album introuvable")
    })
    @PatchMapping("/{id}")
    public AlbumDTO patch(
            @Parameter(description = "Identifiant de l'album", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouveau propriétaire de l'album", required = false)
            @RequestParam(required = false) Long ownerUserId,
            @Parameter(description = "Nouveau titre de l'album", required = false)
            @RequestParam(required = false) String titre
    ) {
        return mapper.toDTO(
                patcher.execute(id, ownerUserId, titre)
        );
    }
}
