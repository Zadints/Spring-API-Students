package org.zadints.zadintsapi.dto.auth.request;

import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.zadints.zadintsapi.entity.account.RoleEntity;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUserRequest {
    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
    private LocalDate birthDate;

    @NotBlank(message = "El nombre visible es obligatorio")
    @Size(max = 20)
    private String displayName;

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 100)
    private String state;

    @NotBlank(message = "La biografía es obligatoria")
    @Size(max = 500)
    private String biography;
}
