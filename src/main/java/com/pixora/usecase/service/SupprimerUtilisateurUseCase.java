package com.pixora.usecase.service;

import com.pixora.domain.repository.UtilisateurRepository;

public class SupprimerUtilisateurUseCase {

    private final UtilisateurRepository repository;

    public SupprimerUtilisateurUseCase(UtilisateurRepository repository) {
        this.repository = repository;
    }

    public void execute(Long id) {
        repository.deleteById(id);
    }
}
