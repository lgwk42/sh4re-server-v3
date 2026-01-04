package com.process.sh4re.domain.subject.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.unit.domain.entity.Unit;
import com.process.sh4re.domain.user.domain.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "subjects")
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sub_id", unique = true, nullable = false)
    private Long id;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "sub_created_at", nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "sub_updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "sub_name", nullable = false)
    private String name;

    @Column(name = "sub_year", nullable = false)
    private Integer year;

    @Column(name = "sub_description")
    private String description;

    @Column(name = "sub_grade", nullable = false)
    @Builder.Default
    private Integer grade = 0;

    @Column(name = "fk_teacher_id")
    private Long teacherId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_teacher_id", insertable = false, updatable = false)
    private User teacher;

    @ElementCollection
    @CollectionTable(name = "subject_students", joinColumns = @JoinColumn(name = "fk_sub_id"))
    @Column(name = "fk_student_id")
    @Builder.Default
    private List<Long> studentIds = new ArrayList<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "subject_students",
        joinColumns = @JoinColumn(name = "fk_sub_id", insertable = false, updatable = false),
        inverseJoinColumns = @JoinColumn(name = "fk_student_id", insertable = false, updatable = false)
    )
    @Builder.Default
    private List<User> students = new ArrayList<>();

    @Transient
    @Builder.Default
    private List<Long> unitIds = new ArrayList<>();

    @OneToMany(mappedBy = "subject", fetch = FetchType.LAZY)
    @Builder.Default
    private List<Unit> units = new ArrayList<>();

    public boolean isOwnedBy(Long userId) {
        return this.teacherId != null && this.teacherId.equals(userId);
    }

    public boolean addStudent(Long studentId) {
        if (studentId == null || this.studentIds.contains(studentId)) {
            return false;
        }
        this.studentIds.add(studentId);
        return true;
    }

}
