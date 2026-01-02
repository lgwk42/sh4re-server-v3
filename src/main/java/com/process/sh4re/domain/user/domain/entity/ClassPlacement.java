package com.process.sh4re.domain.user.domain.entity;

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
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "classplacements")
public class ClassPlacement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cp_id", unique = true, nullable = false)
    private Long id;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "cp_created_at", nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "cp_updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "cp_year", nullable = false)
    private Integer year;

    @Column(name = "cp_grade", nullable = false)
    private Integer grade;

    @Column(name = "cp_class_number", nullable = false)
    private Integer classNumber;

    @Column(name = "cp_student_number", nullable = false)
    private Integer studentNumber;

    @Column(name = "fk_u_id", nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_u_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    public void changeGrade(Integer grade) {
        this.grade = grade;
    }

    public void changeClassNumber(Integer classNumber) {
        this.classNumber = classNumber;
    }

    public void changeStudentNumber(Integer studentNumber) {
        this.studentNumber = studentNumber;
    }
}
