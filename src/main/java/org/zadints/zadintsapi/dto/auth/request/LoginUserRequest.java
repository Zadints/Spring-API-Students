package org.zadints.zadintsapi.dto.auth.request;

import jakarta.validation.constraints.NotBlank;

public record LoginUserRequest(
        @NotBlank(message = "El usuario es obligatorio")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        String password
) {

}
