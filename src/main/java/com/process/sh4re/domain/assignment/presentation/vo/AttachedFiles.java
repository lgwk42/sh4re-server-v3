package com.process.sh4re.domain.assignment.presentation.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record AttachedFiles(
        @NotNull(message = "첨부 파일들은 값이 있어야합니다.")
        List<AttachedFile> attachedFiles
) {
}
