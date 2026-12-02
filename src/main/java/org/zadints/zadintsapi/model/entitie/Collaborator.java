package org.zadints.zadintsapi.model.entitie;

import java.util.UUID;

public record Collaborator(
        UUID collaborator_uuid,
        String name,
        String link,
        String description,
        byte[] image
) {
}
