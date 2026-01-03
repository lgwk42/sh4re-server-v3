package com.process.sh4re.domain.assignment.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.assignment.domain.enums.AssignmentStatus;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.unit.domain.entity.Unit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "assignments")
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "as_id", unique = true, nullable = false)
    private Long assignmentId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "as_created_at", nullable = false)
    private LocalDateTime assignmentCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "as_updated_at", nullable = false)
    private LocalDateTime assignmentUpdatedAt;

    @Column(name = "as_title", nullable = false)
    private String assignmentTitle;

    @Column(columnDefinition = "TEXT", name = "as_description", nullable = false)
    private String assignmentDescription;

    @Column(columnDefinition = "TEXT", name = "as_input_example")
    private String assignmentInputExample;

    @Column(columnDefinition = "TEXT", name = "as_output_example")
    private String assignmentOutputExample;

    @Column(name = "as_deadline", nullable = false)
    private LocalDateTime assignmentDeadline;

    @Column(name = "as_status", nullable = false)
    @Builder.Default
    private AssignmentStatus assignmentStatus = AssignmentStatus.PENDING;

    private Long assignmentAuthorId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fk_sub_id", referencedColumnName = "sub_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Subject assignmentSubject;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fk_un_id", referencedColumnName = "un_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Unit assignmentUnit;
}
