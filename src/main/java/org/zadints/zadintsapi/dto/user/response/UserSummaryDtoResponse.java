package org.zadints.zadintsapi.dto.user.response;

import org.zadints.zadintsapi.entity.account.RoleEntity;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * la lista de colaboraciones del proeycto se llaman directamente desde un endpoint tomando como dat oel is del usuario
 **/
public record UserSummaryDtoResponse(
        UUID uuid,
        String username,
        String email,
        String password,
        String phone,
        RoleEntity role,
        OffsetDateTime createAt,
        UserProfileDtoResponse profile

){}
