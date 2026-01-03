package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.common.exception.ValidationException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class SubjectDescriptionBlankException extends ValidationException {
    public SubjectDescriptionBlankException() {
        super(SubjectStatusCode.SUBJECT_DESCRIPTION_BLANK);
    }
}
