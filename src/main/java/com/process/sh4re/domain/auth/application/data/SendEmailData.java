package com.process.sh4re.domain.auth.application.data;

import lombok.Builder;

public class SendEmailData {
    @Builder
    public record Command(
            String email
    ) {
    }
}
