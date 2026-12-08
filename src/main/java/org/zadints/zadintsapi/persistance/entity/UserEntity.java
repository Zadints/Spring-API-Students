package org.zadints.zadintsapi.persistance.entity;

import jakarta.persistence.*;
import lombok.*;
import org.zadints.zadintsapi.model.enums.Roles;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Entity
@Table(
        name = "users",
        indexes = {
            @Index(
                    name = "idx_user_email",
                    columnList = "email"
            )
        },
        check = {
            @CheckConstraint(
                    name = "chk_users_phone",
                    constraint = "LEN(phone) = 9"
            )
        },
        comment = "Esta tabla es de aprendizaje no dedicada a producción"
)
public class UserEntity {

    @Id
    private UUID uuid;
    private String username;
    private String email;
    private String password;
    private String phone;
    private LocalDate birthDate;
    private Roles role;
}
