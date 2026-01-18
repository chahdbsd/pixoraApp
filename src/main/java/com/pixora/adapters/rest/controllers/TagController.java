package com.pixora.adapters.rest.controllers;

import com.pixora.usecase.dto.TagDTO;
import com.pixora.usecase.mapper.TagUseCaseMapper;
import com.pixora.usecase.service.CreerTagUseCase;
import com.pixora.usecase.service.ListerTagsUseCase;
import com.pixora.usecase.service.SupprimerTagUseCase;
import com.pixora.usecase.service.ModifierTagUseCase;
import com.pixora.usecase.service.PatchTagUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
public class TagController {

    private final CreerTagUseCase creer;
    private final ListerTagsUseCase lister;
    private final SupprimerTagUseCase supprimer;
    private final ModifierTagUseCase modifier;
    private final PatchTagUseCase patcher;
    private final TagUseCaseMapper mapper;

    public TagController(
            CreerTagUseCase creer,
            ListerTagsUseCase lister,
            SupprimerTagUseCase supprimer,
            ModifierTagUseCase modifier,
            PatchTagUseCase patcher,
            TagUseCaseMapper mapper
    ) {
        this.creer = creer;
        this.lister = lister;
        this.supprimer = supprimer;
        this.modifier = modifier;
        this.patcher = patcher;
        this.mapper = mapper;
    }

    @Operation(
            summary = "Créer un tag",
            description = "Crée un nouveau tag qui pourra être associé à des photos ou des albums."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tag créé",
                    content = @Content(schema = @Schema(implementation = TagDTO.class))),
            @ApiResponse(responseCode = "400", description = "Label de tag invalide"),
            @ApiResponse(responseCode = "409", description = "Un tag avec ce label existe déjà")
    })
    @PostMapping
    public TagDTO create(
            @Parameter(description = "Libellé du tag (ex: vacances, famille)", required = true)
            @RequestParam String label) {
        return mapper.toDTO(creer.execute(label));
    }

    @Operation(
            summary = "Lister tous les tags",
            description = "Retourne la liste de tous les tags disponibles."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des tags renvoyée",
                    content = @Content(schema = @Schema(implementation = TagDTO.class)))
    })
    @GetMapping
    public List<TagDTO> list() {
        return lister.execute()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Operation(
            summary = "Supprimer un tag",
            description = "Supprime un tag existant par son identifiant."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Tag supprimé"),
            @ApiResponse(responseCode = "404", description = "Tag introuvable")
    })
    @DeleteMapping("/{id}")
    public void delete(
            @Parameter(description = "Identifiant du tag à supprimer", required = true)
            @PathVariable Long id) {
        supprimer.execute(id);
    }

    @Operation(
            summary = "Remplacer un tag",
            description = "Remplace complètement le label d’un tag."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tag mis à jour",
                    content = @Content(schema = @Schema(implementation = TagDTO.class))),
            @ApiResponse(responseCode = "400", description = "Label invalide"),
            @ApiResponse(responseCode = "404", description = "Tag introuvable")
    })
    @PutMapping("/{id}")
    public TagDTO put(
            @Parameter(description = "Identifiant du tag", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouveau label du tag", required = true)
            @RequestParam String label
    ) {
        return mapper.toDTO(modifier.execute(id, label));
    }

    @Operation(
            summary = "Modifier partiellement un tag",
            description = "Met à jour partiellement un tag (par exemple uniquement son label)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tag mis à jour",
                    content = @Content(schema = @Schema(implementation = TagDTO.class))),
            @ApiResponse(responseCode = "400", description = "Label invalide"),
            @ApiResponse(responseCode = "404", description = "Tag introuvable")
    })
    @PatchMapping("/{id}")
    public TagDTO patch(
            @Parameter(description = "Identifiant du tag", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouveau label du tag", required = false)
            @RequestParam(required = false) String label
    ) {
        return mapper.toDTO(patcher.execute(id, label));
    }
}
