package com.pixora.frameworks.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pixora.usecase.event.PhotoUploadedEvent;
import com.pixora.usecase.service.HandlePhotoUploadedEventUseCase;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@ConditionalOnProperty(
        name = "KAFKA_ENABLED",
        havingValue = "true",
        matchIfMissing = false
)
@Component
public class PhotoUploadedConsumer {

    private final HandlePhotoUploadedEventUseCase useCase;
    private final ObjectMapper objectMapper;

    public PhotoUploadedConsumer(HandlePhotoUploadedEventUseCase useCase,
                                 ObjectMapper objectMapper) {
        this.useCase = useCase;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(
            topics = "${pixora.kafka.topics.photo-uploaded:photo-uploaded}",
            groupId = "pixora"
    )
    public void consume(String message) throws JsonProcessingException {
        PhotoUploadedEvent event =
                objectMapper.readValue(message, PhotoUploadedEvent.class);
        useCase.handle(event);
    }
}
