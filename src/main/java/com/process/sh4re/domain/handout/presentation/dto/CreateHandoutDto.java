package com.process.sh4re.domain.handout.presentation.dto;

import com.process.sh4re.domain.handout.application.data.CreateHandoutData;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;
import java.util.stream.Collectors;

public class CreateHandoutDto {

    @Builder
    public record AttachedFileRequest(
            @NotNull(message = "파일 ID는 필수입니다.")
            Long id
    ) {}

    @Builder
    public record Request(
            @NotBlank(message = "제목은 필수입니다.")
            String title,

            @NotBlank(message = "설명은 필수입니다.")
            String description,

            @NotNull(message = "과목 ID는 필수입니다.")
            Long subjectId,

            @Valid
            List<AttachedFileRequest> attachedFiles
    ) {
        public CreateHandoutData.Command toCommand() {
            List<CreateHandoutData.AttachedFileInfo> fileInfos = attachedFiles != null
                    ? attachedFiles.stream()
                        .map(file -> CreateHandoutData.AttachedFileInfo.builder()
                                .id(file.id())
                                .build())
                        .collect(Collectors.toList())
                    : List.of();

            return CreateHandoutData.Command.builder()
                    .title(this.title)
                    .description(this.description)
                    .subjectId(this.subjectId)
                    .attachedFiles(fileInfos)
                    .build();
        }
    }

    @Builder
    public record AttachedFileResponse(
            Long id,
            String title,
            String filename,
            String contentType,
            Long size,
            String accessUrl
    ) {}

    @Builder
    public record Response(
            Long id,
            String title,
            String description,
            Long subjectId,
            List<AttachedFileResponse> attachedFiles
    ) {}
}
