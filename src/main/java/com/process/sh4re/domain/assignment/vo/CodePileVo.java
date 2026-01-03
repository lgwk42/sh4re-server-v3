package com.process.sh4re.domain.assignment.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record CodePileVo(
        @NotNull(message = "파일들은 값이 있어야합니다.")
        FilesVo.Response files,
        @NotNull(message = "폴더들은 값이 있어야합니다.")
        FoldersVo.Response folders
) {
}
