package com.process.sh4re.domain.subject.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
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
@Table(name = "subjects")
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sub_id", unique = true, nullable = false)
    private Long subjectId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "sub_created_at", nullable = false)
    private LocalDateTime subjectCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "sub_updated_at", nullable = false)
    private LocalDateTime subjectUpdatedAt;

    @Column(name = "sub_name", nullable = false)
    private String subjectName;

    @Column(name = "sub_description", nullable = false)
    private String subjectDescription;

    @Column(name = "sub_grade", nullable = false)
    @Builder.Default
    private Integer subjectGrade = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_cp_id", referencedColumnName = "cp_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private ClassPlacement classPlacement;
}
