package org.zadints.zadintsapi.persistance.entity;

import jakarta.persistence.*;
import lombok.*;
import org.zadints.zadintsapi.model.enums.Role;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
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
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;
    private String username;
    @Column(unique = true)
    private String email;
    private String password;
    private String phone;

    @Column(name = "bird_date", nullable = false)
    private LocalDate birthDate;

    @Enumerated
    private Role role;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL, targetEntity = RoleEntity.class)
    @JoinColumn(name = "role_id", nullable = false)
    private RoleEntity roles;
    /*
    @ManyToMany
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_uuid"),
            inverseJoinColumns = @JoinColumn(name = "role_uuid")
    )
    @Column(name = "custom_rol_uuid")
    private String customRolUuid;
    */
}
