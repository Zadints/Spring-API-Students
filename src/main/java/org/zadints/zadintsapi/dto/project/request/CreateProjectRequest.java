package org.zadints.zadintsapi.dto.project.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;
import org.zadints.zadintsapi.enums.ProjectStatus;
import org.zadints.zadintsapi.enums.ProjectType;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record CreateProjectRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100)
        String name,

        @NotNull(message = "El estado es obligatorio")
        ProjectStatus status,

        @NotNull(message = "El tipo es obligatorio")
        ProjectType type,

        @NotBlank(message = "El problema es obligatorio")
        @Size(max = 500)
        String problem,

        @NotBlank(message = "La solución es obligatoria")
        @Size(max = 500)
        String solution,

        @NotBlank(message = "El resultado es obligatorio")
        @Size(max = 500)
        String result,

        @URL
        @NotNull(message = "el repositorio de github es obligatorio")
        String linkRepository,

        @NotEmpty(message = "La imagen es obligatoria")
        @URL
        String linkImage,

        @NotBlank(message = "El creador es obligatorio")
        @Size(max = 100)
        UUID createById,

        @NotNull(message = "La fecha de creación es obligatoria")
        @PastOrPresent(message = "La fecha no puede ser futura")
        LocalDate createAt,

        @PositiveOrZero(message = "Los commits no pueden ser negativos")
        int commits,

        @NotEmpty(message = "Debe registrar al menos una tecnología")
        List<@NotBlank @Size(max = 50) String> stack,

        @NotNull(message = "La lista de colaboradores es obligatoria")
        List<@NotNull String> collaboratorListID

) {
}
