package com.process.sh4re.domain.assignment.presentation.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record CodePieceVo(
        @NotBlank(message = "코드 제목은 필수입니다.")
        String title,
        @NotBlank(message = "코드 내용은 필수입니다.")
        String content,
        @NotBlank(message = "코드 언어는 필수입니다.")
        String language
) {
}
