package com.pixora.adapters.rest.controllers;

import com.pixora.usecase.dto.UtilisateurDTO;
import com.pixora.usecase.mapper.UtilisateurUseCaseMapper;
import com.pixora.usecase.service.*;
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

    // POST
    @PostMapping
    public UtilisateurDTO create(
            @RequestParam String email,
            @RequestParam String nom
    ) {
        return mapper.toDTO(creer.execute(email, nom));
    }

    // GET all
    @GetMapping
    public List<UtilisateurDTO> list() {
        return lister.execute().stream()
                .map(mapper::toDTO)
                .toList();
    }

    // GET by id
    @GetMapping("/{id}")
    public UtilisateurDTO get(@PathVariable Long id) {
        return mapper.toDTO(recuperer.execute(id));
    }

    // PUT
    @PutMapping("/{id}")
    public UtilisateurDTO update(
            @PathVariable Long id,
            @RequestParam String email,
            @RequestParam String nom
    ) {
        return mapper.toDTO(modifier.execute(id, email, nom));
    }

    // PATCH
    @PatchMapping("/{id}")
    public UtilisateurDTO patch(
            @PathVariable Long id,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String nom
    ) {
        return mapper.toDTO(patcher.execute(id, email, nom));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        supprimer.execute(id);
    }
}
