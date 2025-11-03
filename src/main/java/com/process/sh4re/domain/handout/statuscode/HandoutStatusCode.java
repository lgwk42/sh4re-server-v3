package com.process.sh4re.domain.handout.statuscode;

import com.process.sh4re.global.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum HandoutStatusCode implements StatusCode {
    HANDOUT_NOT_FOUND("H001", "수업 자료를 찾을 수 없습니다.", HttpStatus.NOT_FOUND);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;
}