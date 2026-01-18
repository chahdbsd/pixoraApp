package com.pixora.adapters.rest.controllers;

import com.pixora.usecase.dto.UtilisateurDTO;
import com.pixora.usecase.mapper.UtilisateurUseCaseMapper;
import com.pixora.usecase.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final CreerUtilisateurUseCase creer;
    private final ListerUtilisateursUseCase lister;
    private final RecupererUtilisateurParIdUseCase recuperer;
    private final ModifierUtilisateurUseCase modifier;
    private final PatchUtilisateurUseCase patcher;
    private final SupprimerUtilisateurUseCase supprimer;
    private final UtilisateurUseCaseMapper mapper;

    public UserController(
            CreerUtilisateurUseCase creer,
            ListerUtilisateursUseCase lister,
            RecupererUtilisateurParIdUseCase recuperer,
            ModifierUtilisateurUseCase modifier,
            PatchUtilisateurUseCase patcher,
            SupprimerUtilisateurUseCase supprimer,
            UtilisateurUseCaseMapper mapper
    ) {
        this.creer = creer;
        this.lister = lister;
        this.recuperer = recuperer;
        this.modifier = modifier;
        this.patcher = patcher;
        this.supprimer = supprimer;
        this.mapper = mapper;
    }

    @Operation(
            summary = "Créer un utilisateur",
            description = "Crée un nouvel utilisateur avec email et nom."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur créé",
                    content = @Content(schema = @Schema(implementation = UtilisateurDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "409", description = "Un utilisateur avec cet email existe déjà")
    })
    @PostMapping
    public UtilisateurDTO create(
            @Parameter(description = "Email de l'utilisateur", required = true)
            @RequestParam String email,
            @Parameter(description = "Nom complet de l'utilisateur", required = true)
            @RequestParam String nom
    ) {
        return mapper.toDTO(creer.execute(email, nom));
    }

    @Operation(
            summary = "Lister les utilisateurs",
            description = "Retourne la liste de tous les utilisateurs."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des utilisateurs renvoyée",
                    content = @Content(schema = @Schema(implementation = UtilisateurDTO.class)))
    })
    @GetMapping
    public List<UtilisateurDTO> list() {
        return lister.execute().stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Operation(
            summary = "Récupérer un utilisateur",
            description = "Récupère un utilisateur à partir de son identifiant."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur trouvé",
                    content = @Content(schema = @Schema(implementation = UtilisateurDTO.class))),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable")
    })
    @GetMapping("/{id}")
    public UtilisateurDTO get(
            @Parameter(description = "Identifiant de l'utilisateur", required = true)
            @PathVariable Long id) {
        return mapper.toDTO(recuperer.execute(id));
    }

    @Operation(
            summary = "Remplacer un utilisateur",
            description = "Remplace complètement les informations d’un utilisateur."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur mis à jour",
                    content = @Content(schema = @Schema(implementation = UtilisateurDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable")
    })
    @PutMapping("/{id}")
    public UtilisateurDTO update(
            @Parameter(description = "Identifiant de l'utilisateur", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouvel email", required = true)
            @RequestParam String email,
            @Parameter(description = "Nouveau nom", required = true)
            @RequestParam String nom
    ) {
        return mapper.toDTO(modifier.execute(id, email, nom));
    }

    @Operation(
            summary = "Modifier partiellement un utilisateur",
            description = "Met à jour partiellement un utilisateur (email et/ou nom)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur mis à jour",
                    content = @Content(schema = @Schema(implementation = UtilisateurDTO.class))),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides"),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable")
    })
    @PatchMapping("/{id}")
    public UtilisateurDTO patch(
            @Parameter(description = "Identifiant de l'utilisateur", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouvel email", required = false)
            @RequestParam(required = false) String email,
            @Parameter(description = "Nouveau nom", required = false)
            @RequestParam(required = false) String nom
    ) {
        return mapper.toDTO(patcher.execute(id, email, nom));
    }

    @Operation(
            summary = "Supprimer un utilisateur",
            description = "Supprime un utilisateur par son identifiant."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Utilisateur supprimé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable")
    })
    @DeleteMapping("/{id}")
    public void delete(
            @Parameter(description = "Identifiant de l'utilisateur", required = true)
            @PathVariable Long id) {
        supprimer.execute(id);
    }
}
