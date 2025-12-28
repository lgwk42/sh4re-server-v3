package com.process.sh4re.global.error.statuscode;

public interface StatusCode {
    String getCode();
    String getMessage();
    ErrorCategory getErrorCategory();
}
