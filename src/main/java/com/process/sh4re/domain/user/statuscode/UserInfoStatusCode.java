package com.process.sh4re.domain.user.statuscode;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserInfoStatusCode implements StatusCode {
    USER_INFO_STATUS_CODE("USER_INFO_STATUS_CODE", "학생 정보를 찾을 수 없습니다."),
    ;

    private final String code;
    private final String message;
}
