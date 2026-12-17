package org.zadints.zadintsapi.dto.user.response;

import org.zadints.zadintsapi.enums.ThemeProfile;

import java.time.LocalDate;
import java.util.UUID;

public record UserProfileDtoResponse (
        UUID uuid,
        LocalDate birthDate,
        String displayName,
        String state,
        String biography,
        ThemeProfile theme
        //aqui falta la imagen del usuario
) {}
