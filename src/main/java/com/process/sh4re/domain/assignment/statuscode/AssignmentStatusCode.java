package com.process.sh4re.domain.assignment.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AssignmentStatusCode implements StatusCode {
    NOT_PROPER_ROLE("NOT_PROPER_ROLE", "적절하지 않은 역할입니다.", ErrorCategory.FORBIDDEN)
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
