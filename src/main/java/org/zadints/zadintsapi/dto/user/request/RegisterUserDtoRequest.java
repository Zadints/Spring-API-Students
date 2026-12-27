package org.zadints.zadintsapi.dto.user.request;

import jakarta.validation.constraints.*;
import org.springframework.web.multipart.MultipartFile;
import org.zadints.zadintsapi.validation.image.ValidImage;

import java.time.LocalDate;

public record RegisterUserDtoRequest(

        @NotBlank(message = "La contraseña debe existir")
        @Size(min = 3, max = 40)
        String username,

        @NotBlank(message = "El correo no peude ser blanco")
        @Email
        String email,

        @NotBlank(message = "La contraseña debe existir")
        @Size(min = 8, max = 72)
        String password,

        @NotBlank(message = "El código de país es obligatorio")
        @Pattern(
                regexp = "^\\+[1-9]\\d{0,3}$",
                message = "El código de país no es válido"
        )
        String countryCode,

        @NotBlank(message = "El número de celular es obligatorio")
        @Pattern(
                regexp = "^\\d{6,14}$",
                message = "El número telefónico debe contener entre 6 y 14 dígitos"
        )
        String phone,

        @NotNull(message = "La fecha de nacimiento es obligatoria")
        @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
        LocalDate birthDate,

        @Size(max = 20)
        String displayName,

        @NotBlank(message = "El estado es obligatorio")
        @Size(max = 100)
        String stateDescription,

        @ValidImage
        MultipartFile perfilImage,

        @NotBlank(message = "La biografía es obligatoria")
        @Size(max = 500)
        String biography
) {}
