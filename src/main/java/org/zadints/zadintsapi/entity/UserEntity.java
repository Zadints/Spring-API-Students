package org.zadints.zadintsapi.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Entity
@Table(
        name = "users",
        check = {
            @CheckConstraint(
                    name = "chk_users_phone",
                    constraint = "LENGTH(phone) = 9"
            )
        },
        comment = "Esta tabla es de aprendizaje no dedicada a producción"
)
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(length = 40, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(length = 9, nullable = false)
    private String phone;

    @ManyToOne(
            fetch = FetchType.EAGER,
            targetEntity = RoleEntity.class
    )
    @JoinColumn(name = "role", nullable = false)
    private RoleEntity role;

    @CreationTimestamp
    @Column(name = "create_at", nullable = false, updatable = false)
    private OffsetDateTime createAt;

    @OneToOne(
            mappedBy = "user",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private UserProfileEntity profile;
}
