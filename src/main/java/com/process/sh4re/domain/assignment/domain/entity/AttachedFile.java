package com.process.sh4re.domain.assignment.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "attached_files")
public class AttachedFile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "파일 이름은 필수입니다.")
    @Column(nullable = false)
    private String fileName;

    @NotBlank(message = "파일 내용은 필수입니다.")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String fileContent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id", nullable = false)
    private Assignment assignment;
}
