package com.process.sh4re.domain.user.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserStatusCode implements StatusCode {
    DAEHYEON_4_GO("4_JOONG_CHOODOL", "대형사고가 발생했습니다.", ErrorCategory.BAD_REQUEST),
    USER_NOT_FOUND("USER_NOT_FOUND", "유저 정보를 찾을 수 없습니다.", ErrorCategory.NOT_FOUND),
    CLASS_PLACEMENT_NOT_FOUND("CLASS_PLACEMENT_NOT_FOUND", "학적 정보를 찾을 수 없습니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}