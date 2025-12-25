package com.process.sh4re.domain.code.application.data;

import lombok.Builder;

public class UpdateCodeData {

    @Builder
    public record UpdateCodeCommand(
            Long codeId,
            String title,
            String language,
            String description,
            String code
    ) {
    }

    @Builder
    public record UpdateCodeResult(
            Long id,
            String title,
            String language,
            String description
    ) {}
}
