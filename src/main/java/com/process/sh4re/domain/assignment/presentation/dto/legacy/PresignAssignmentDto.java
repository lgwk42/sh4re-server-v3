package com.process.sh4re.domain.assignment.presentation.dto.legacy;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.legacy.PresignAssignmentData;
import com.process.sh4re.domain.assignment.domain.enums.ContentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class PresignAssignmentDto {
    public record Request(
            @NotBlank(message = "제목은 필수 입력값입니다.")
            String title,
            @NotBlank(message = "파일 이름은 필수 입력값입니다.")
            String filename,
            @JsonProperty("content_type")
            @NotBlank(message = "내용 타입은 필수 입력값입니다.")
            ContentType contentType,
            @NotNull(message = "크기는 필수 입력값입니다.")
            Integer size
    ) {
        public PresignAssignmentData.Command toCommand() {
            return PresignAssignmentData.Command.builder()
                    .title(title)
                    .filename(filename)
                    .contentType(contentType)
                    .size(size)
                    .build();
        }
    }

    @Builder
    public record Response(
            @JsonProperty("upload_url")
            String uploadUrl
    ) {
    }
}
