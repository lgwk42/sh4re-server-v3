package com.process.sh4re.domain.code.application.data;

import lombok.Builder;

public class CreateCodeData {

    @Builder
    public record CreateCodeCommand(
            String title,
            String language,
            String description,
            String code
    ) {
    }

    @Builder
    public record CreateCodeResult(
            Long codeId,
            String title,
            String language,
            String description
    ) {
    }

}
