package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.common.exception.ValidationException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class UnitTitleBlankException extends ValidationException {
    public UnitTitleBlankException() {
        super(SubjectStatusCode.UNIT_TITLE_BLANK);
    }
}
