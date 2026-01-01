package com.process.sh4re.domain.notice.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum NoticeStatusCode implements StatusCode {
    DAEHYEON_4_GO("4_JOONG_CHOODOL", "대형사고가 발생했습니다.", ErrorCategory.BAD_REQUEST),
    NOTICE_NOT_FOUND("NOTICE_NOT_FOUND", "공지가 존재하지 않습니다.", ErrorCategory.NOT_FOUND),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}