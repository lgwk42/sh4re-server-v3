package com.process.sh4re.domain.user.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.domain.user.domain.enums.Theme;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Getter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "u_id", unique = true, nullable = false)
    private Long id;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "u_created_at", nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "u_updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "u_username", nullable = false, length = 12, unique = true)
    private String username;

    @JsonIgnore
    @Column(name = "u_password", nullable = false, length = 255)
    private String password;

    @Column(name = "u_email", nullable = false, length = 255, unique = true)
    private String email;

    @Column(name = "u_name", nullable = false, length = 10)
    private String name;

    @Column(name = "u_admission_year", nullable = false)
    private Integer admissionYear;

    @Enumerated(EnumType.STRING)
    @Column(name = "u_role", nullable = false)
    @Builder.Default
    private Role role = Role.STUDENT;

    @Enumerated(EnumType.STRING)
    @Column(name = "u_theme", nullable = false)
    @Builder.Default
    private Theme theme = Theme.LIGHT;

    @Column(name = "fk_sch_id", nullable = false)
    private Long schoolId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_sch_id", insertable = false, updatable = false)
    private School school;

    public boolean isAdmin() {
        return role == Role.ADMIN;
    }

    public void changeEmail(String email) {
        this.email = email;
    }

    public void changeUsername(String username) { this.username = username; }

    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }

    public void changeName(String name) {
        this.name = name;
    }

    public void changeTheme(Theme theme) {
        this.theme = theme;
    }
}
