package com.process.sh4re.global.tenant;

import com.process.sh4re.global.statuscode.ErrorCategory;
import com.process.sh4re.global.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum TenantStatusCode implements StatusCode {
    TENANT_NOT_FOUND("TENANT_NOT_FOUND", "테넌트 정보를 찾을 수 없습니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
