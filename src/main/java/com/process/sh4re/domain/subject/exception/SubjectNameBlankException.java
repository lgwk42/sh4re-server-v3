package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.common.exception.ValidationException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class SubjectNameBlankException extends ValidationException {
    public SubjectNameBlankException() {
        super(SubjectStatusCode.SUBJECT_NAME_BLANK);
    }
}
