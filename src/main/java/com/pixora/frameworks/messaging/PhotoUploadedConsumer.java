package com.pixora.frameworks.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pixora.usecase.event.PhotoUploadedEvent;
import com.pixora.usecase.service.HandlePhotoUploadedEventUseCase;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

// Consommateur Kafka pour l'événement de photo uploadée
@ConditionalOnProperty(
        name = "KAFKA_ENABLED",
        havingValue = "true",
        matchIfMissing = false
)
@Component
public class PhotoUploadedConsumer {

    // Use case qui traite l'événement côté métier
    private final HandlePhotoUploadedEventUseCase useCase;

    // Utilisé pour convertir le JSON en objet Java
    private final ObjectMapper objectMapper;

    // Injection des dépendances (use case + ObjectMapper)
    public PhotoUploadedConsumer(HandlePhotoUploadedEventUseCase useCase,
                                 ObjectMapper objectMapper) {
        this.useCase = useCase;
        this.objectMapper = objectMapper;
    }

    // Méthode appelée automatiquement quand un message arrive sur le topic Kafka
    @KafkaListener(
            topics = "${pixora.kafka.topics.photo-uploaded:photo-uploaded}",
            groupId = "pixora"
    )
    public void consume(String message) throws JsonProcessingException {
        // Conversion du message JSON en PhotoUploadedEvent
        PhotoUploadedEvent event =
                objectMapper.readValue(message, PhotoUploadedEvent.class);

        // Délègue le traitement de l'événement au use case
        useCase.handle(event);
    }
}
