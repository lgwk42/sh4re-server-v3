package com.process.sh4re.domain.assignment.application.data.legacy;

import com.process.sh4re.domain.assignment.domain.enums.ContentType;
import lombok.Builder;

public class PresignAssignmentData {
    @Builder
    public record Command(
            String title,
            String filename,
            ContentType contentType,
            Integer size
    ) {
    }

    @Builder
    public record Result(
            String uploadUrl
    ) {
    }
}
