package org.example.observation.dto;

import java.time.LocalDateTime;

public class HealthObservationResponse {
    private final Long id;
    private final Long petId;
    private final String note;
    private final LocalDateTime recordedAt;

    public HealthObservationResponse(Long id, Long petId, String note, LocalDateTime recordedAt) {
        this.id = id;
        this.petId = petId;
        this.note = note;
        this.recordedAt = recordedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getPetId() {
        return petId;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }
}
