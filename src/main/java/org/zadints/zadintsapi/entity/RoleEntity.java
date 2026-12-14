package org.zadints.zadintsapi.entity;

import jakarta.persistence.*;
import lombok.*;
import org.zadints.zadintsapi.enums.Role;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "role_entity")
public class RoleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long role_id;

    @Enumerated(EnumType.STRING)
    private Role role;
}
