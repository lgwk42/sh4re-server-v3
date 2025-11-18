package com.process.sh4re.domain.classplacement.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.auth.domain.User;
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
@AllArgsConstructor
@Builder
@Table(name = "classplacements")
public class ClassPlacement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cp_id", unique = true, nullable = false)
    private Long classPlacementId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "cp_created_at", nullable = false)
    private LocalDateTime classPlacementCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "cp_updated_at", nullable = false)
    private LocalDateTime classPlacementUpdatedAt;

    @Column(name = "fk_u_id", nullable = false)
    private Long classPlacementUserId;

    @Column(name = "fk_u_admission_year", nullable = false)
    private Integer classPlacementUserSchoolYear;

    @Column(name = "cp_grade", nullable = false)
    private Integer classPlacementUserGrade;

    @Column(name = "cp_class_number", nullable = false)
    private Integer classPlacementUserClassNumber;

    @Column(name = "cp_student_number", nullable = false)
    private Integer classPlacementUserStudentNumber;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private User user;
}
