package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.common.exception.ValidationException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class UnitDescriptionBlankException extends ValidationException {
    public UnitDescriptionBlankException() {
        super(SubjectStatusCode.UNIT_DESCRIPTION_BLANK);
    }
}
