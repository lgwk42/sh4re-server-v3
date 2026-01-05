package com.process.sh4re.domain.user.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ClassInfoStatusCode implements StatusCode {
    CLASS_INFO_NOT_FOUND("CLASS_INFO_NOT_FOUND", "반 정보를 찾을 수 없습니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
