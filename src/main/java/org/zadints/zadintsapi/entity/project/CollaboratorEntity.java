package org.zadints.zadintsapi.entity.project;

import jakarta.persistence.Column;

import java.util.UUID;

public record CollaboratorEntity(
        UUID collaborator_uuid,

        @Column
        String name,
        String link,
        String image
) {
}
