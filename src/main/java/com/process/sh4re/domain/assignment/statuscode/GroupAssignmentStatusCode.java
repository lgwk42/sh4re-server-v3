package com.process.sh4re.domain.assignment.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GroupAssignmentStatusCode implements StatusCode {
    //403
    NO_AUTHORITY_FOR_GROUP_ASSIGNMENT("NO_AUTHORITY_FOR_GROUP_ASSIGNMENT", "그룹 과제를 수정할 권한이 없습니다.", ErrorCategory.FORBIDDEN),

    // 404
    GROUP_ASSIGNMENT_NOT_FOUND("GROUP_ASSIGNMENT_NOT_FOUND", "존재하지 않는 그룹 과제입니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
