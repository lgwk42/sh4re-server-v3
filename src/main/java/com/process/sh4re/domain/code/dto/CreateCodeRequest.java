package com.process.sh4re.domain.code.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

import com.process.sh4re.domain.code.domain.Code;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.assignment.domain.Assignment;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CreateCodeRequest(
        @NotBlank String title,
        @NotBlank String language,
        String description,
        @NotBlank String code,
        Long assignmentId,
        Boolean useAiDescription
) {
    public Code toEntity(Long authorId, ClassPlacement classPlacement, Assignment assignment) {
        return toEntityWithDescription(authorId, classPlacement, assignment, this.description);
    }

    public Code toEntityWithDescription(Long authorId, ClassPlacement classPlacement, Assignment assignment, String finalDescription) {
        return Code.builder()
                .title(title)
                .language(language)
                .description(finalDescription)
                .code(code)
                .classPlacement(classPlacement)
                .assignment(assignment)
                .schoolYear(LocalDate.now().getYear())
                .authorId(authorId)
                .build();
    }
}