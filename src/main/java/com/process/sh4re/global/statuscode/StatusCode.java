package com.process.sh4re.global.statuscode;

public interface StatusCode {
    String getCode();
    String getMessage();
    ErrorCategory getErrorCategory();
}
