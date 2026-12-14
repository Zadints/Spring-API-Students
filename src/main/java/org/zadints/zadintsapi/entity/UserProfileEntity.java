package org.zadints.zadintsapi.entity;

import jakarta.persistence.*;
import lombok.*;
import org.zadints.zadintsapi.enums.ThemeProfile;
import tools.jackson.databind.annotation.EnumNaming;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "user_profile")
public class UserProfileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(name = "bird_date", nullable = false)
    private LocalDate birthDate;

    @Column(name ="display_name", length = 20 ,nullable = false)
    private String displayName;

    @Column(length = 100 ,nullable = false)
    private String state;

    @Column(nullable = false)
    private String biography;

    @Enumerated(EnumType.STRING)
    @Column(length = 20 ,nullable = false)
    private ThemeProfile theme = ThemeProfile.DARK;

    @OneToOne(
            fetch = FetchType.LAZY,
            targetEntity = UserEntity.class
    )
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private UserEntity user;

}
