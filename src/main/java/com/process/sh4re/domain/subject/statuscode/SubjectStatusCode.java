package com.process.sh4re.domain.subject.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SubjectStatusCode implements StatusCode {
    SUBJECT_NOT_FOUND("SUBJECT_NOT_FOUND", "과목을 찾을 수 없습니다.", ErrorCategory.NOT_FOUND),
    SUBJECT_ACCESS_DENIED("SUBJECT_ACCESS_DENIED", "해당 과목에 대한 접근 권한이 없습니다.", ErrorCategory.FORBIDDEN),
    SUBJECT_CREATE_PERMISSION_DENIED("SUBJECT_CREATE_PERMISSION_DENIED", "과목 생성 권한이 없습니다. 교사만 과목을 생성할 수 있습니다.", ErrorCategory.FORBIDDEN)
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
