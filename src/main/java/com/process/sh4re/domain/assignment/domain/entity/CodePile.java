package com.process.sh4re.domain.assignment.domain.entity;

import com.process.sh4re.domain.assignment.vo.CodePileVo;
import com.process.sh4re.domain.assignment.vo.FilesVo;
import com.process.sh4re.domain.assignment.vo.FoldersVo;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "code_piles")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CodePile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "submission_id", nullable = false)
    private MySubmission submission;

    // JSONB 컬럼
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private FilesVo.Vo files;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private FoldersVo.Vo folders;

    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
