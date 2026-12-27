package org.zadints.zadintsapi.dto.user.request;

import jakarta.validation.constraints.NotBlank;

public record LoginUserDtoRequest(
        @NotBlank(message = "El usuario es obligatorio")
        String username,

        @NotBlank(message = "La contraseña es obligatoria")
        String password
) {

}
