package com.process.sh4re.domain.assignment.application.data.legacy;

import lombok.Builder;

public class MakeFileAccessUrlData {
    @Builder
    public record Result(
            String url
    ) {
    }
}
