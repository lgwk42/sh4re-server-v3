package com.process.sh4re.domain.classplacement.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ClassPlacementStatusCode implements StatusCode {
    DAEHYEON_4_GO("4_JOONG_CHOODOL", "대형사고가 발생했습니다.", ErrorCategory.BAD_REQUEST),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
