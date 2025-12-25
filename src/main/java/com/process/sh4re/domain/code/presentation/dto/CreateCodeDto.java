package com.process.sh4re.domain.code.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateCodeDto {

    public record Request (
            @NotBlank(message = "제목은 필수 입력값입니다.")
            String title,
            @NotBlank(message = "언어는 필수 입력값입니다.")
            String language,
            @NotBlank(message = "설명은 필수 입력값입니다.")
            String description,
            @NotBlank(message = "코드는 필수 입력값입니다.")
            String code,
            @NotNull(message = "과목 ID는 필수 입력값입니다.")
            Long subjectId
    ) {}

    public record Response(
            String message
    ) {}
}