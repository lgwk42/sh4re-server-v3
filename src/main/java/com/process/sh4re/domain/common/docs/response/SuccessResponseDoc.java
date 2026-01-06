package com.process.sh4re.domain.common.docs.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공통 성공 응답")
public abstract class SuccessResponseDoc {
    @Schema(description = "결과 메시지", example = "요청이 성공했습니다.")
    public String message;

    @Schema(description = "API 성공 여부", example = "true")
    public boolean success;
}
