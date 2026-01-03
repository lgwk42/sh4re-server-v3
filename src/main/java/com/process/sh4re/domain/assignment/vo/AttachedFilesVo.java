package com.process.sh4re.domain.assignment.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

public class AttachedFilesVo {
        @Builder
        public record AttachedFile(
                @NotNull(message = "첨부 파일 ID는 필수입니다.")
                Long id,

                @NotBlank(message = "파일 제목은 필수입니다.")
                String title,

                @NotBlank(message = "파일 URL은 필수입니다.")
                String url
        ) {
        }

        @Builder
        public record Response(
                @JsonProperty("attached_files")
                @NotEmpty(message = "첨부 파일 목록은 비어 있을 수 없습니다.")
                List<AttachedFile> attachedFiles
        ) {
        }
}
