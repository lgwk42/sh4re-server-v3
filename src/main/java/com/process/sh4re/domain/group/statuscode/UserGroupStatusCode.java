package com.process.sh4re.domain.group.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserGroupStatusCode implements StatusCode {
    // 404
    USER_GROUP_NOT_FOUND("USER_GROUP_NOT_FOUND", "존재하지 않는 유저 그룹입니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
