package org.zadints.zadintsapi.dto.auth;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "El usuario es obligatorio")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        String password
) {

}
