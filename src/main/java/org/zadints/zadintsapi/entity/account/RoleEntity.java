package org.zadints.zadintsapi.entity.account;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.zadints.zadintsapi.enums.Permission;

import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "role_entity")
public class RoleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long role_id;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(name = "hex_color",length = 50, nullable = false)
    private String hexColor;

    @Enumerated(EnumType.STRING)
    @Column(length = 60, nullable = false)
    private Permission permission = Permission.VIEW;

    @CreationTimestamp
    @Column(name = "create_at", nullable = false)
    private OffsetDateTime createAt;

    @CreationTimestamp
    @Column(name = "update_at", nullable = false)
    private OffsetDateTime updateAt;
}
