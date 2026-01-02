package com.process.sh4re.domain.school.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "schools")
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sch_id", unique = true, nullable = false)
    private Long id;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "sch_created_at", nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "sch_updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "sch_name", nullable = false)
    private String name;

    @Column(name = "sch_code", nullable = false)
    private String code;

    @JsonIgnore
    @Column(name = "sch_tenant_id", nullable = false)
    private String tenantId;
}
