package com.process.sh4re.domain.notice.exception;

import com.process.sh4re.domain.notice.statuscode.NoticeStatusCode;
import com.process.sh4re.global.error.exception.NotFoundException;

public class DaeHyeongNotFoundException extends NotFoundException {
    public DaeHyeongNotFoundException() {
        super(NoticeStatusCode.DAEHYEON_4_GO);
    }

    public DaeHyeongNotFoundException(Throwable cause) {
        super(NoticeStatusCode.DAEHYEON_4_GO, cause);
    }
}
