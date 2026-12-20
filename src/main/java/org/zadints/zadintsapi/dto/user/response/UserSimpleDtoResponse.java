package org.zadints.zadintsapi.dto.user.response;

import org.zadints.zadintsapi.entity.account.RoleEntity;

import java.time.OffsetDateTime;
import java.util.UUID;

public record UserSimpleDtoResponse (
    UUID uuid,
    String username
    //aqui solo la imagen del usuario
){}