package com.process.sh4re.domain.assignment.exception.forbidden;

import com.process.sh4re.domain.assignment.statuscode.TestCaseStatusCode;
import com.process.sh4re.domain.exception.exception.ForbiddenException;

public class NoAuthorityForTestCaseException extends ForbiddenException {
    public NoAuthorityForTestCaseException() {
        super(TestCaseStatusCode.NO_AUTHORITY_FOR_TEST_CASE);
    }

    public NoAuthorityForTestCaseException(Throwable cause) {
        super(TestCaseStatusCode.NO_AUTHORITY_FOR_TEST_CASE, cause);
    }
}
