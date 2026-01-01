package com.process.sh4re.domain.assignment.vo;

import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.util.List;

@Builder
public record FoldersVo(
        @NotEmpty
        List<FolderVo> folders
) {
}
