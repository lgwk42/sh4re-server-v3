package com.process.sh4re.domain.subject.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;
import jakarta.persistence.*;
import lombok.*;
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

    @Column(name = "sub_year", nullable = false)
    private Integer subjectYear;

    @Column(name = "sub_description", nullable = false)
    private String subjectDescription;

    @Column(name = "sub_grade", nullable = false)
    @Builder.Default
    private Integer subjectGrade = 0;

    @Column(name = "fk_user_id", nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_user_id", insertable = false, updatable = false)
    private User user;

}
