package org.zadints.zadintsapi.dto.project.response;

import lombok.Builder;
import org.zadints.zadintsapi.dto.user.response.UserSimpleDtoResponse;
import org.zadints.zadintsapi.entity.account.UserEntity;
import org.zadints.zadintsapi.enums.ProjectStatus;
import org.zadints.zadintsapi.enums.ProjectType;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Builder
public record ProjectSummaryDtoResponse(
        UUID uuid,
        String name,
        ProjectStatus status,
        ProjectType type,
        String problem,
        String solution,
        String result,
        String linkRepository,
        String linkImage,
        UserEntity createBy,
        OffsetDateTime createAt,
        int commits,
        List<String> technology,
        Set<UserSimpleDtoResponse> collaborators
) {
}
