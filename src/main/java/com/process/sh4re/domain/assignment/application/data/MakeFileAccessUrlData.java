package com.process.sh4re.domain.assignment.application.data;

import lombok.Builder;

public class MakeFileAccessUrlData {
    @Builder
    public record Result(
            String url
    ) {
    }
}
