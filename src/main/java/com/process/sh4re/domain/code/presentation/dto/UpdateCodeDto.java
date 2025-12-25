package com.process.sh4re.domain.code.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

public class UpdateCodeDto {

    @Builder
    public record Request(
            @NotBlank(message = "제목은 필수 입력값입니다.")
            String title,
            @NotBlank(message = "언어는 필수 입력값입니다.")
            String language,
            @NotBlank(message = "설명은 필수 입력값입니다.")
            String description,
            @NotBlank(message = "코드는 필수 입력값입니다.")
            String code
    ) {}

    @Builder
    public record Response(
            Long id,
            String title,
            String language,
            String description
    ) {}
}
