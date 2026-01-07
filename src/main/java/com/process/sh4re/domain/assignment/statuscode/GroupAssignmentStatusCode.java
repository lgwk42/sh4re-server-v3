package com.process.sh4re.domain.assignment.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GroupAssignmentStatusCode implements StatusCode {
    // 404
    GROUP_ASSIGNMENT_NOT_FOUND("GROUP_ASSIGNMENT_NOT_FOUND", "존재하지 않는 그룹 과제입니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
