package com.process.sh4re.domain.assignment.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record Folder(
        @JsonProperty("folder_name")
        @NotBlank(message = "폴더명은 값이 있어야합니다.")
        String folderName,
        @NotNull(message = "파일들은 값이 있어야합니다.")
        Files files,
        @NotNull(message = "폴더들은 값이 있어야합니다.")
        Folders folders
) {
}
