package com.process.sh4re.domain.assignment.domain.entity;

import com.process.sh4re.domain.assignment.domain.enums.AssignmentStatus;
import com.process.sh4re.domain.user.domain.entity.ClassInfo;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(
        name = "class_assignment",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"classinfo_id", "assignment_id"}
        )
)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClassAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private AssignmentStatus status = AssignmentStatus.PENDING;

    @Column(nullable = false)
    private LocalDateTime deadline;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classinfo_id", nullable = false)
    private ClassInfo classInfo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id", nullable = false)
    private Assignment assignment;
}