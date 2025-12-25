package com.process.sh4re.domain.assignment.application.data;

import lombok.Builder;

public class FindAttachedFileData {
    @Builder
    public record Result(
            Long id,
            String title,
            String url
    ) {
    }
}
