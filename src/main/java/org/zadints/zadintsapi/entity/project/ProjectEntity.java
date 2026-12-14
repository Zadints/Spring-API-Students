package org.zadints.zadintsapi.entity.project;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.zadints.zadintsapi.entity.account.UserEntity;
import org.zadints.zadintsapi.enums.ProjectStatus;
import org.zadints.zadintsapi.enums.ProjectType;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "project")
public class ProjectEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private  UUID uuid;

    @Column(length = 30, nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProjectStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProjectType type;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String problem;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String solution;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String result;

    @Column( name = "link_repository",nullable = false, length = 500)
    private String linkRepository;

    @Column(name = "link_image", nullable = false, length = 500)
    private String linkImage;

    @ManyToOne(fetch = FetchType.LAZY, targetEntity = UserEntity.class)
    @JoinColumn(nullable = false, name = "create_by")
    private UserEntity createBy;

    @CreationTimestamp
    @Column(name = "create_at", nullable = false, updatable = false)
    private OffsetDateTime createAt;

    @Column(nullable = false)
    private int commits = 0;

    @ElementCollection
    @CollectionTable(
            name = "project_stack",
            joinColumns = @JoinColumn(name = "project_id")
    )
    @Builder.Default
    @Column(nullable = false)
    private List<String> technology;

    @Builder.Default
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "project_collaborators",
            joinColumns = @JoinColumn(name = "project_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id"),
            uniqueConstraints = @UniqueConstraint(
                    name = "uk_project_collaborator",
                    columnNames = {"project_id", "user_id"}
            )
    )
    private List<UserEntity> collaborators = new ArrayList<>();
}
