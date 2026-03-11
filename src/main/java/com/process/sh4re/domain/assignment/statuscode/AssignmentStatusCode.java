package com.process.sh4re.domain.assignment.statuscode;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AssignmentStatusCode implements StatusCode {
    // 400
    WRONG_FILE_SIZE("WRONG_FILE_SIZE", "잘못된 파일 크기입니다."),

    // 403
    NO_AUTHORITY_FOR_ASSIGNMENT("NO_AUTHORITY_FOR_ASSIGNMENT", "과제를 수정할 권한이 없습니다."),
    NOT_PROPER_ROLE("NOT_PROPER_ROLE", "적절하지 않은 역할입니다."),

    // 404
    ASSIGNMENT_NOT_FOUND("ASSIGNMENT_NOT_FOUND", "존재하지 않는 과제입니다."),
    MY_SUBMISSION_NOT_FOUND("MY_SUBMISSION_NOT_FOUND", "존재하지 않는 제출물입니다."),
    ;

    private final String code;
    private final String message;
}
