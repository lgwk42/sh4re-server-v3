package com.process.sh4re.domain.assignment.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.util.List;

public class FilesVo {
        @Builder
        public record File(
                @JsonProperty("file_name")
                @NotBlank(message = "파일 이름은 값이 있어야 합니다.")
                String fileName,

                @JsonProperty("file_content")
                @NotBlank(message = "파일 내용은 값이 있어야 합니다.")
                String fileContent
        ) {
        }

        @Builder
        public record Response(
                @NotEmpty(message = "파일 목록은 비어 있을 수 없습니다.")
                List<File> files
        ) {
        }
}
