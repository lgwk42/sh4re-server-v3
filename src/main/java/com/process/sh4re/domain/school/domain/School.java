package com.process.sh4re.domain.school.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.global.domain.Base;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "schools")
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sch_id", unique = true, nullable = false)
    private Long schoolId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "sch_created_at", nullable = false)
    private LocalDateTime schoolCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "sch_updated_at", nullable = false)
    private LocalDateTime schoolUpdatedAt;

    @Column(name = "sch_name", nullable = false)
    private String schoolName;

    @Column(name = "sch_code", nullable = false)
    private String schoolCode;

    @JsonIgnore
    @Column(name = "sch_db_url", nullable = false)
    private String schoolDBUrl;

    @JsonIgnore
    @Column(name = "sch_db_username", nullable = false)
    private String schoolDBUsername;

    @JsonIgnore
    @Column(name = "sch_db_password", nullable = false)
    private String schoolDBPassword;

    @JsonIgnore
    @Column(name = "sch_tenant_id", nullable = false)
    private String schoolTenantId;
}
