package com.pixora.usecase.service;

import com.pixora.domain.entities.Tag;
import com.pixora.domain.repository.TagRepository;
import com.pixora.domain.exception.BadRequestException;
import com.pixora.domain.exception.NotFoundException;


public class ModifierTagUseCase {

    private final TagRepository repository;

    public ModifierTagUseCase(TagRepository repository) {
        this.repository = repository;
    }

    /**
     * Modification complète d'un tag (PUT).
     * Règles possibles :
     * - le tag doit exister
     * - label obligatoire et non vide
     */
    public Tag execute(Long id, String label) {

        Tag tag = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tag non trouvé"));

        if (label == null || label.isBlank()) {
            throw new BadRequestException("label est obligatoire pour la modification");
        }

        tag.setLabel(label);

        return repository.save(tag);
    }
}
