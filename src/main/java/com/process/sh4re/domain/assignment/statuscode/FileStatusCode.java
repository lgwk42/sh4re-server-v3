package com.process.sh4re.domain.assignment.statuscode;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum FileStatusCode implements StatusCode {
    // 404
    FILE_NOT_FOUND("FILE_NOT_FOUND", "존재하지 않는 파일입니다."),
    ;

    private final String code;
    private final String message;
}
