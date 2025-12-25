package com.process.sh4re.domain.code.application.dto;

public record CreateCodeCommand(
        String title,
        String language,
        String description,
        String code,
        Long subjectId
) {
}
