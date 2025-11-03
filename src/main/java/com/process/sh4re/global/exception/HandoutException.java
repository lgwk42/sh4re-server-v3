package com.process.sh4re.global.exception;

import com.process.sh4re.domain.handout.statuscode.HandoutStatusCode;

public class HandoutException extends ApplicationException {
    private HandoutException(HandoutStatusCode statusCode) {
        super(statusCode);
    }

    public static HandoutException of(HandoutStatusCode statusCode) {
        return new HandoutException(statusCode);
    }
}