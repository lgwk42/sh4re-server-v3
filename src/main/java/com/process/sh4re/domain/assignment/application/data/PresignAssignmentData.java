package com.process.sh4re.domain.assignment.application.data;

import lombok.Builder;

import java.io.File;

public class PresignAssignmentData {
    @Builder
    public record Command(
            String title,
            File file
    ) {
    }

    @Builder
    public record Result(
            String id,
            String title,
            String fileUrl
    ) {
    }
}
