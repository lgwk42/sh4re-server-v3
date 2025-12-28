package com.process.sh4re.domain.handout.presentation.dto;

import com.process.sh4re.domain.handout.application.data.UpdateHandoutData;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;
import java.util.stream.Collectors;

public class UpdateHandoutDto {

    @Builder
    public record AttachedFileRequest(
            @NotNull(message = "파일 ID는 필수입니다.")
            Long id,

            @NotBlank(message = "파일 제목은 필수입니다.")
            String title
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
        public UpdateHandoutData.Command toCommand(Long handoutId) {
            List<UpdateHandoutData.AttachedFileInfo> fileInfos = attachedFiles != null
                    ? attachedFiles.stream()
                        .map(file -> UpdateHandoutData.AttachedFileInfo.builder()
                                .id(file.id())
                                .title(file.title())
                                .build())
                        .collect(Collectors.toList())
                    : List.of();

            return UpdateHandoutData.Command.builder()
                    .handoutId(handoutId)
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
