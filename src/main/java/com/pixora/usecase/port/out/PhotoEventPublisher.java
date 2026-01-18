package com.pixora.usecase.port.out;

import com.pixora.usecase.event.PhotoUploadedEvent;

// Port de sortie pour publier les événements liés aux photos
public interface PhotoEventPublisher {

    // Publie un événement quand une photo a été uploadée
    void publishPhotoUploaded(PhotoUploadedEvent event);
}
