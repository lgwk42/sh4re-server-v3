package com.process.sh4re.domain.common.statuscode;

public interface StatusCode {
    String getCode();
    String getMessage();
    ErrorCategory getErrorCategory();
}
