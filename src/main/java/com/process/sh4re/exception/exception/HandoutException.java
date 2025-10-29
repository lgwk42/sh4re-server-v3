package com.process.sh4re.exception.exception;

import com.process.sh4re.exception.status_code.HandoutStatusCode;

public class HandoutException extends ApplicationException {
  private HandoutException(HandoutStatusCode statusCode) {
    super(statusCode);
  }

  public static HandoutException of(HandoutStatusCode statusCode) {
    return new HandoutException(statusCode);
  }
}