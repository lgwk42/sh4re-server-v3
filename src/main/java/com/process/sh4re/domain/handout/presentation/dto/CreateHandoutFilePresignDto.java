package com.process.sh4re.domain.handout.presentation.dto;

import com.process.sh4re.domain.handout.application.data.CreateHandoutFilePresignData;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class CreateHandoutFilePresignDto {

    @Builder
    public record Request(
            @NotBlank(message = "제목은 필수입니다.")
            String title,

            @NotBlank(message = "파일명은 필수입니다.")
            String filename,

            @NotBlank(message = "파일 형식은 필수입니다.")
            String contentType,

            @NotNull(message = "파일 크기는 필수입니다.")
            @Min(value = 1, message = "파일 크기는 최소 1바이트 이상이어야 합니다.")
            Long size
    ) {
        public CreateHandoutFilePresignData.Command toCommand() {
            return CreateHandoutFilePresignData.Command.builder()
                    .title(this.title)
                    .filename(this.filename)
                    .contentType(this.contentType)
                    .size(this.size)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String title,
            String filename,
            String contentType,
            Long size,
            String uploadUrl
    ) {}
}
