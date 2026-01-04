package com.process.sh4re.domain.user.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ClassPlacementStatusCode implements StatusCode {
    CLASS_PLACEMENT_NOT_FOUND("CLASS_PLACEMENT_NOT_FOUND", "존재하지 않는 반입니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
