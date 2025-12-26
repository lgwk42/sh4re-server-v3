package com.process.sh4re.domain.assignment.presentation.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record Files(
        @NotNull(message = "파일은 값이 존재해야합니다.")
        List<File> files
) {
}
