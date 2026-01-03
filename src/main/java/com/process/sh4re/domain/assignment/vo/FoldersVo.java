package com.process.sh4re.domain.assignment.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

public class FoldersVo {
        @Builder
        public record Folder(
                @JsonProperty("folder_name")
                @NotBlank(message = "폴더명은 값이 있어야 합니다.")
                String folderName,

                @NotNull(message = "파일들은 값이 있어야 합니다.")
                FilesVo.Response files,

                @NotNull(message = "하위 폴더들은 값이 있어야 합니다.")
                Response folders
        ) {
        }

        @Builder
        public record Response(
                @NotEmpty(message = "폴더 목록은 비어 있을 수 없습니다.")
                List<Folder> folders
        ) {
        }
}
