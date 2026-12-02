package org.zadints.zadintsapi.model.entitie;

import java.time.LocalDateTime;
import java.util.UUID;

public class Audit {
    private UUID uuid;
    private String message;
    private LocalDateTime createAt;

    public Audit(String message) {
        this.uuid = UUID.randomUUID();
        this.message = message;
        this.createAt = LocalDateTime.now();
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }
}
