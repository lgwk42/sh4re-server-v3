package com.process.sh4re.domain.code.statuscode;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CodeStatusCode implements StatusCode {
    CODE_NOT_FOUND("CODE_NOT_FOUND", "코드를 찾을 수 없습니다."),
    CODE_ACCESS_FORBIDDEN("CODE_ACCESS_FORBIDDEN", "코드에 접근할 권한이 없습니다."),
    COMMENT_NOT_FOUND("COMMENT_NOT_FOUND", "댓글을 찾을 수 없습니다."),
    COMMENT_ACCESS_FORBIDDEN("COMMENT_ACCESS_FORBIDDEN", "댓글에 접근할 권한이 없습니다."),
    INVALID_LANGUAGE_TYPE("INVALID_LANGUAGE_TYPE", "지원되지 않는 언어 타입입니다."),
    INVALID_SORT_TYPE("INVALID_SORT_TYPE", "유효하지 않은 정렬 타입입니다. RECENT 또는 POPULAR만 사용 가능합니다.");

    private final String code;
    private final String message;
}