package com.pixora.adapters.rest.controllers;

import com.pixora.usecase.dto.FavoriDTO;
import com.pixora.usecase.mapper.FavoriUseCaseMapper;
import com.pixora.usecase.service.AjouterFavoriUseCase;
import com.pixora.usecase.service.ListerFavorisUseCase;
import com.pixora.usecase.service.RetirerFavoriUseCase;
import com.pixora.usecase.service.ModifierFavoriUseCase;
import com.pixora.usecase.service.PatchFavoriUseCase;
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

    @PostMapping
    public FavoriDTO add(@RequestParam Long userId,
                         @RequestParam Long photoId) {
        return mapper.toDTO(
                ajouter.execute(userId, photoId)
        );
    }

    @GetMapping
    public List<FavoriDTO> list(@RequestParam Long userId) {
        return lister.execute(userId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @DeleteMapping
    public void remove(@RequestParam Long userId,
                       @RequestParam Long photoId) {
        retirer.execute(userId, photoId);
    }

    @PutMapping("/{id}")
    public FavoriDTO put(
            @PathVariable Long id,
            @RequestParam Long userId,
            @RequestParam Long photoId
    ) {
        return mapper.toDTO(
                modifier.execute(id, userId, photoId)
        );
    }

    @PatchMapping("/{id}")
    public FavoriDTO patch(
            @PathVariable Long id,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long photoId
    ) {
        return mapper.toDTO(
                patcher.execute(id, userId, photoId)
        );
    }
}
