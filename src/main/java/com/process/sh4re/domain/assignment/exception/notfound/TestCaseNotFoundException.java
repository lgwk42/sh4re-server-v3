package com.process.sh4re.domain.assignment.exception.notfound;

import com.process.sh4re.domain.assignment.statuscode.TestCaseStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class TestCaseNotFoundException extends NotFoundException {
    public TestCaseNotFoundException() {
        super(TestCaseStatusCode.TEST_CASE_NOT_FOUND);
    }

    public TestCaseNotFoundException(Throwable cause) {
        super(TestCaseStatusCode.TEST_CASE_NOT_FOUND, cause);
    }
}
