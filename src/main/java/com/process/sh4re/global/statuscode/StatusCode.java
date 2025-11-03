package com.process.sh4re.global.statuscode;

import org.springframework.http.HttpStatus;

public interface StatusCode {
    String getCode();

    String getMessage();

    HttpStatus getHttpStatus();
}