package com.process.sh4re.domain.assignment.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.global.domain.Base;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.domain.unit.domain.Unit;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
    private LocalDateTime assigmentCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "as_updated_at", nullable = false)
    private LocalDateTime assigmentUpdatedAt;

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

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fk_sub_id", referencedColumnName = "sub_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Subject subject;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fk_un_id", referencedColumnName = "un_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Unit unit;
}
