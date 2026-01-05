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
@Builder
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "subjects")
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @CreationTimestamp
    @JsonIgnore
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer year;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    @Builder.Default
    private Integer grade = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_teacher_id", nullable = false)
    private User teacher;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "subject_students",
        joinColumns = @JoinColumn(name = "fk_subject_id"),
        inverseJoinColumns = @JoinColumn(name = "fk_student_id")
    )
    @Builder.Default
    private List<User> students = new ArrayList<>();

    @OneToMany(mappedBy = "subject", fetch = FetchType.LAZY)
    @Builder.Default
    private List<Unit> units = new ArrayList<>();

    public boolean isOwnedBy(Long userId) {
        return this.teacher != null && this.teacher.getId().equals(userId);
    }

    public void updateInfo(String name, Integer year, String description, Integer grade) {
        if (name != null) {
            this.name = name.trim();
        }
        if (year != null) {
            this.year = year;
        }
        if (description != null) {
            this.description = description.trim();
        }
        if (grade != null) {
            this.grade = grade;
        }
    }

    public boolean addStudent(User student) {
        if (student == null || this.students.contains(student)) {
            return false;
        }
        this.students.add(student);
        return true;
    }

    public static Subject create(String name, String description, Integer year,
                                 Integer grade, User teacher) {
        return Subject.builder()
                .name(name.trim())
                .description(description.trim())
                .year(year)
                .grade(grade)
                .teacher(teacher)
                .build();
    }

}
