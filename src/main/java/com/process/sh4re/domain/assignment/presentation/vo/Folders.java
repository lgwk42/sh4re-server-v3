package com.process.sh4re.domain.assignment.presentation.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record Folders(
        @NotNull(message = "파일들은 값이 있어야합니다.")
        List<Folder> folders
) {
}
