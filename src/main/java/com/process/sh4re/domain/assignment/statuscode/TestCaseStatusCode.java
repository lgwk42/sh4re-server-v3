package com.process.sh4re.domain.assignment.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TestCaseStatusCode implements StatusCode {
    // 404
    TEST_CASE_NOT_FOUND("TEST_CASE_NOT_FOUND", "존재하지 않는 테스트케이스입니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
