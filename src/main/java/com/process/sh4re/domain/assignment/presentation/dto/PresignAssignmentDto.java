package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.PresignAssignmentData;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

import java.io.File;

public class PresignAssignmentDto {
    public record Request(
            @NotBlank(message = "제목은 필수 입력값입니다.")
            String title,
            File file
    ) {
        public PresignAssignmentData.Command toCommand() {
            return PresignAssignmentData.Command.builder()
                    .title(title)
                    .file(file)
                    .build();
        }
    }

    @Builder
    public record Response(
            String id,
            String title,
            @JsonProperty("file_url")
            String fileUrl
    ) {
    }
}
