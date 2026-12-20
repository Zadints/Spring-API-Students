package org.zadints.zadintsapi.entity.audit;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.zadints.zadintsapi.entity.account.RoleEntity;
import org.zadints.zadintsapi.entity.account.UserEntity;
import org.zadints.zadintsapi.enums.AuditType;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "audit")
public class AuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private String message;

    @Column(nullable = false, updatable = false)
    @Enumerated(EnumType.STRING)
    private AuditType type;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private OffsetDateTime createAt;

    @ManyToOne(
            fetch = FetchType.LAZY,
            targetEntity = UserEntity.class
    )
    @JoinColumn(updatable = false)
    private UserEntity author;
}
