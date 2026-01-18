package com.pixora.adapters.rest.controllers;

import com.pixora.usecase.dto.FavoriDTO;
import com.pixora.usecase.mapper.FavoriUseCaseMapper;
import com.pixora.usecase.service.AjouterFavoriUseCase;
import com.pixora.usecase.service.ListerFavorisUseCase;
import com.pixora.usecase.service.RetirerFavoriUseCase;
import com.pixora.usecase.service.ModifierFavoriUseCase;
import com.pixora.usecase.service.PatchFavoriUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favoris")
public class FavoriController {

    private final AjouterFavoriUseCase ajouter;
    private final RetirerFavoriUseCase retirer;
    private final ListerFavorisUseCase lister;
    private final ModifierFavoriUseCase modifier;
    private final PatchFavoriUseCase patcher;
    private final FavoriUseCaseMapper mapper;

    public FavoriController(
            AjouterFavoriUseCase ajouter,
            RetirerFavoriUseCase retirer,
            ListerFavorisUseCase lister,
            ModifierFavoriUseCase modifier,
            PatchFavoriUseCase patcher,
            FavoriUseCaseMapper mapper
    ) {
        this.ajouter = ajouter;
        this.retirer = retirer;
        this.lister = lister;
        this.modifier = modifier;
        this.patcher = patcher;
        this.mapper = mapper;
    }

    @Operation(
            summary = "Ajouter un favori",
            description = "Ajoute une photo aux favoris d’un utilisateur."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Favori créé",
                    content = @Content(schema = @Schema(implementation = FavoriDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Utilisateur ou photo introuvable"),
            @ApiResponse(responseCode = "409", description = "La photo est déjà dans les favoris de l’utilisateur")
    })
    @PostMapping
    public FavoriDTO add(
            @Parameter(description = "Identifiant de l'utilisateur", required = true)
            @RequestParam Long userId,
            @Parameter(description = "Identifiant de la photo", required = true)
            @RequestParam Long photoId) {
        return mapper.toDTO(
                ajouter.execute(userId, photoId)
        );
    }

    @Operation(
            summary = "Lister les favoris d’un utilisateur",
            description = "Retourne la liste des photos marquées en favori par un utilisateur."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des favoris renvoyée",
                    content = @Content(schema = @Schema(implementation = FavoriDTO.class))),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable")
    })
    @GetMapping
    public List<FavoriDTO> list(
            @Parameter(description = "Identifiant de l'utilisateur", required = true)
            @RequestParam Long userId) {
        return lister.execute(userId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Operation(
            summary = "Retirer un favori",
            description = "Retire une photo des favoris d’un utilisateur."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Favori supprimé"),
            @ApiResponse(responseCode = "404", description = "Favori introuvable")
    })
    @DeleteMapping
    public void remove(
            @Parameter(description = "Identifiant de l'utilisateur", required = true)
            @RequestParam Long userId,
            @Parameter(description = "Identifiant de la photo", required = true)
            @RequestParam Long photoId) {
        retirer.execute(userId, photoId);
    }

    @Operation(
            summary = "Remplacer un favori",
            description = "Remplace complètement un favori (utilisateur et photo associés)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Favori mis à jour",
                    content = @Content(schema = @Schema(implementation = FavoriDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Favori introuvable")
    })
    @PutMapping("/{id}")
    public FavoriDTO put(
            @Parameter(description = "Identifiant du favori", required = true)
            @PathVariable Long id,
            @Parameter(description = "Identifiant de l'utilisateur", required = true)
            @RequestParam Long userId,
            @Parameter(description = "Identifiant de la photo", required = true)
            @RequestParam Long photoId
    ) {
        return mapper.toDTO(
                modifier.execute(id, userId, photoId)
        );
    }

    @Operation(
            summary = "Modifier partiellement un favori",
            description = "Met à jour partiellement un favori (utilisateur et/ou photo)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Favori mis à jour",
                    content = @Content(schema = @Schema(implementation = FavoriDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Favori introuvable")
    })
    @PatchMapping("/{id}")
    public FavoriDTO patch(
            @Parameter(description = "Identifiant du favori", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouvel identifiant d'utilisateur", required = false)
            @RequestParam(required = false) Long userId,
            @Parameter(description = "Nouvel identifiant de photo", required = false)
            @RequestParam(required = false) Long photoId
    ) {
        return mapper.toDTO(
                patcher.execute(id, userId, photoId)
        );
    }
}
