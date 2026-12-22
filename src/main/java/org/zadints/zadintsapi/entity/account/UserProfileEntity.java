package org.zadints.zadintsapi.entity.account;

import jakarta.persistence.*;
import lombok.*;
import org.zadints.zadintsapi.enums.ThemeProfile;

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

    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Column(name ="display_name", length = 20 ,nullable = false)
    private String displayName;

    @Column(name = "state_description",length = 100 ,nullable = false)
    private String stateDescription;

    //aqui la imagen del usuario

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
