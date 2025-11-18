package com.process.sh4re.domain.code.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.assignment.domain.Assignment;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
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
@Table(name = "codes")
public class Code {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "co_id", nullable = false)
    private Long codeId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "co_created_at", nullable = false)
    private LocalDateTime codeCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "co_updated_at", nullable = false)
    private LocalDateTime codeUpdatedAt;

    @Column(name = "co_title", nullable = false)
    private String codeTitle;

    @Column(name = "co_language", nullable = false)
    private String codeLanguage;

    @Column(columnDefinition = "TEXT", name = "co_desciption", nullable = false)
    private String codeDescription;

    @Column(columnDefinition = "TEXT", name = "co_body_code", nullable = false)
    private String codeBodyCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_cp_id", nullable = false, insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private ClassPlacement classPlacement;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    @NotNull
    private Integer schoolYear;

    @NotNull
    private Long authorId;
}