package com.pixora.frameworks.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pixora.usecase.event.PhotoUploadedEvent;
import com.pixora.usecase.port.out.PhotoEventPublisher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

// Producteur Kafka qui publie les événements
@Component
public class PhotoUploadedProducer implements PhotoEventPublisher {

    // Client Kafka utilisé pour envoyer les messages
    private final KafkaTemplate<String, String> kafkaTemplate;

    // Sert à sérialiser
    private final ObjectMapper objectMapper;

    // Nom du topic
    private final String topic;

    // Injection du KafkaTemplate, de l'ObjectMapper et du nom du topic
    public PhotoUploadedProducer(
            KafkaTemplate<String, String> kafkaTemplate,
            ObjectMapper objectMapper,
            @Value("${pixora.kafka.topics.photo-uploaded:photo-uploaded}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
        this.topic = topic;
    }

    // Implémentation du port PhotoEventPublisher
    @Override
    public void publishPhotoUploaded(PhotoUploadedEvent event) {
        try {
            // Clé du message
            String key = event.getPhotoId() != null ? event.getPhotoId().toString() : null;

            // Sérialisation de l'événement en JSON
            String payload = objectMapper.writeValueAsString(event);

            // Envoi du message sur le topic Kafka
            kafkaTemplate.send(topic, key, payload);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erreur de sérialisation Kafka", e);
        }
    }
}
