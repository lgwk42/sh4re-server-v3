package com.process.sh4re.domain.assignment.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "test_cases")
public class TestCase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "입력값은 필수입니다.")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String input;

    @NotBlank(message = "출력값은 필수입니다.")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String output;

    @JsonProperty("is_public")
    @NotNull(message = "공개 여부는 필수입니다.")
    @Column(nullable = false)
    private Boolean isPublic;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id", nullable = false)
    private Assignment assignment;
}
