package com.process.sh4re.domain.auth.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "이메일 발송 요청", example = """
    {
        "email": "student01@example.com"
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class SendEmailRequestDoc {
    @Schema(description = "이메일")
    private String email;
}
