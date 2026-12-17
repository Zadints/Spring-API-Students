package org.zadints.zadintsapi.dto.project.response;

import org.zadints.zadintsapi.entity.account.UserEntity;
import org.zadints.zadintsapi.enums.ProjectStatus;
import org.zadints.zadintsapi.enums.ProjectType;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record ProjectSimpleDtoResponse (
        UUID uuid,
        String name,
        ProjectStatus status,
        String result,
        String linkRepository,
        String linkImage,
        OffsetDateTime createAt,
        List<String> technology,
        List<UserEntity> collaborators
){}
