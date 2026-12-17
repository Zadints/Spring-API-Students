package org.zadints.zadintsapi.dto.user.request;

import jakarta.validation.constraints.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

public record RegisterUserRequest(

        @NotNull(message = "La fecha de nacimiento es obligatoria")
        @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
        LocalDate birthDate,

        @NotBlank(message = "El nombre visible es obligatorio")
        @Size(max = 20)
        String displayName,

        @NotBlank(message = "El estado es obligatorio")
        @Size(max = 100)
        String state,

        @NotNull(message = "Debes ingresar la imagen de perfil")
        @NotEmpty(message = "La imagen de perfil no puede estar vacía")
        MultipartFile perfilImage,

        @NotBlank(message = "La biografía es obligatoria")
        @Size(max = 500)
        String biography
) {}
