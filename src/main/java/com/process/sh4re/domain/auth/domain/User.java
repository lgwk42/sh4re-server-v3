package com.process.sh4re.domain.auth.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.school.domain.School;
import jakarta.persistence.*;

import java.time.LocalDateTime;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "u_id", unique = true, nullable = false)
    private Long userId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "u_created_at", nullable = false)
    private LocalDateTime userCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "u_updated_at", nullable = false)
    private LocalDateTime userUpdatedAt;

    @Column(name = "u_username", nullable = false, length = 12, unique = true)
    private String userUsername;

    @JsonIgnore
    @Column(name = "u_password", nullable = false, length = 255)
    private String userPassword;

    @Column(name = "u_email", nullable = false, length = 255, unique = true)
    private String userEmail;

    @Column(name = "u_name", nullable = false, length = 10)
    private String userName;

    @Column(name = "u_admission_year", nullable = false)
    private Integer userAdmissionYear;

    @Enumerated(EnumType.STRING)
    @Column(name = "u_role", nullable = false)
    @Builder.Default
    private Role userRole = Role.STUDENT;

    @Enumerated(EnumType.STRING)
    @Column(name = "u_theme", nullable = false)
    @Builder.Default
    private Theme userTheme = Theme.LIGHT;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "fk_sch_id", referencedColumnName = "sch_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private School userSchool;
}
