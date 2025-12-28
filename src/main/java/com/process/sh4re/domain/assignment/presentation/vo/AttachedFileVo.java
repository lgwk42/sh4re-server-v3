package com.process.sh4re.domain.assignment.presentation.vo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record AttachedFileVo(
        @NotNull(message = "첨부 파일 ID는 필수입니다.")
        Long id,
        @NotBlank(message = "파일 제목은 필수입니다.")
        String title,
        @NotBlank(message = "파일 URL은 필수입니다.")
        String url
) {
}
