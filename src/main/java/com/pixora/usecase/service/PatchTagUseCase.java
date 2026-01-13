package com.pixora.usecase.service;

import com.pixora.domain.entities.Tag;
import com.pixora.domain.repository.TagRepository;
import com.pixora.domain.exception.BadRequestException;
import com.pixora.domain.exception.NotFoundException;


public class PatchTagUseCase {

    private final TagRepository repository;

    public PatchTagUseCase(TagRepository repository) {
        this.repository = repository;
    }

    public Tag execute(Long id, String label) {

        Tag tag = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tag non trouvé"));

        if (label != null) {
            if (label.isBlank()) {
                throw new BadRequestException("label ne peut pas être vide");
            }
            tag.setLabel(label);
        }

        return repository.save(tag);
    }
}
