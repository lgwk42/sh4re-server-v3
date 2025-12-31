package com.process.sh4re.domain.assignment.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record FileVo(
        @JsonProperty("file_name")
        @NotBlank(message = "파일 이름은 값이 있어야 합니다.")
        String fileName,
        @JsonProperty("file_content")
        @NotBlank(message = "파일 내용은 값이 있어야 합니다.")
        String fileContent
) {
}
