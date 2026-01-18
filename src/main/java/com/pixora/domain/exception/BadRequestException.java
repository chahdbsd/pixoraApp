package com.pixora.domain.exception;

// Exception métier levée quand la requête est invalide (données incorrectes)
public class BadRequestException extends RuntimeException {

    // Constructeur qui prend un message explicatif
    public BadRequestException(String message) {
        super(message);
    }
}
