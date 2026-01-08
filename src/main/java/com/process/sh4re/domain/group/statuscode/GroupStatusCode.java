package com.process.sh4re.domain.group.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GroupStatusCode implements StatusCode {
    GROUP_NOT_FOUND("GROUP_NOT_FOUND", "해당 그룹을 찾을 수 없습니다.", ErrorCategory.NOT_FOUND),
    USER_GROUP_ALREADY_EXISTS_EXCEPTION("USER_GROUP_ALREADY_EXISTS_EXCEPTION", "이미 그룹에 속한 학생입니다.", ErrorCategory.CONFLICT),
    GROUP_ACCESS_DENIED("GROUP_ACCESS_DENIED", "이 그룹에 대한 권한이 없습니다.", ErrorCategory.FORBIDDEN);

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
