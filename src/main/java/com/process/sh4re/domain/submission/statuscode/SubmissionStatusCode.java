package com.process.sh4re.domain.submission.statuscode;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SubmissionStatusCode implements StatusCode {
    // 403
    NO_AUTHORITY_FOR_SUBMISSION("NO_AUTHORITY_FOR_SUBMISSION", "제출에 접근할 권한이 없습니다."),

    // 404
    SUBMISSION_NOT_FOUND("SUBMISSION_NOT_FOUND", "존재하지 않는 제출입니다."),
    ;

    private final String code;
    private final String message;
}