package com.process.sh4re.domain.assignment.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TestCaseStatusCode implements StatusCode {
    // 403
    NO_AUTHORITY_FOR_TEST_CASE("NO_AUTHORITY_FOR_TEST_CASE", "테스트 케이스를 수정할 권한이 없습니다.", ErrorCategory.FORBIDDEN),

    // 404
    TEST_CASE_NOT_FOUND("TEST_CASE_NOT_FOUND", "존재하지 않는 테스트케이스입니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
