package com.process.sh4re.domain.notice.exception;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.notice.statuscode.NoticeStatusCode;

public class DaeHyeongNotFoundException extends NotFoundException {
    public DaeHyeongNotFoundException() {
        super(NoticeStatusCode.DAEHYEON_4_GO);
    }

    public DaeHyeongNotFoundException(Throwable cause) {
        super(NoticeStatusCode.DAEHYEON_4_GO, cause);
    }
}
