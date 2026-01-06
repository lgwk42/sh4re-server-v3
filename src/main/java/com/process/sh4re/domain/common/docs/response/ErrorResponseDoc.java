package com.process.sh4re.domain.common.docs.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공통 오류 발생 응답")
public abstract class ErrorResponseDoc {
    @Schema(description = "에러 코드", example = "JWT_EXPIRED")
    public String code;

    @Schema(description = "결과 메시지", example = "요청이 실패했습니다.")
    public String message;

    @Schema(description = "API 성공 여부", example = "false")
    public boolean success;
}
