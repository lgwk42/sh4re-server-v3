package com.process.sh4re.domain.user.statuscode;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserStatusCode implements StatusCode {
    USER_NOT_FOUND("USER_NOT_FOUND", "존재하지 않는 유저입니다."),
    CLASS_PLACEMENT_NOT_FOUND("CLASS_PLACEMENT_NOT_FOUND", "학적 정보가 존재하지 않습니다."),
    ;

    private final String code;
    private final String message;
}