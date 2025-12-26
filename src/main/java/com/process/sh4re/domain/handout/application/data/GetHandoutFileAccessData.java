package com.process.sh4re.domain.handout.application.data;

import lombok.Builder;

public class GetHandoutFileAccessData {

    @Builder
    public record Command(
            Long fileId
    ) {
        public static Command from(Long fileId) {
            return Command.builder()
                    .fileId(fileId)
                    .build();
        }
    }

    @Builder
    public record Result(
            Long id,
            String title,
            String filename,
            String contentType,
            Long size,
            String downloadUrl
    ) {}
}
