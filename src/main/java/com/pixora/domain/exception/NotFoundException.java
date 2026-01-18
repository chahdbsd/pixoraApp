package com.pixora.domain.exception;

// Exception métier levée quand une ressource demandée n'existe pas
public class NotFoundException extends RuntimeException {

    // Constructeur qui prend un message explicatif
    public NotFoundException(String message) {
        super(message);
    }
}
