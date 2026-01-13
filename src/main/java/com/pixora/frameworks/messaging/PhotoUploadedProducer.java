package com.pixora.frameworks.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pixora.usecase.event.PhotoUploadedEvent;
import com.pixora.usecase.port.out.PhotoEventPublisher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PhotoUploadedProducer implements PhotoEventPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private final String topic;

    public PhotoUploadedProducer(
            KafkaTemplate<String, String> kafkaTemplate,
            ObjectMapper objectMapper,
            @Value("${pixora.kafka.topics.photo-uploaded:photo-uploaded}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
        this.topic = topic;
    }

    @Override
    public void publishPhotoUploaded(PhotoUploadedEvent event) {
        try {
            String key = event.getPhotoId() != null ? event.getPhotoId().toString() : null;
            String payload = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(topic, key, payload);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erreur de sérialisation Kafka", e);
        }
    }
}
