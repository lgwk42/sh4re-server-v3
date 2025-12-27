package com.process.sh4re.global.exception;

import org.springframework.http.HttpStatusCode;

public class BadRequestException extends ApplicationException {

  public BadRequestException(String message) {
    super(message);
  }

  public BadRequestException(HttpStatusCode statusCode) {
    super(statusCode);
  }

  public BadRequestException(String message, HttpStatusCode statusCode) {
    super(message, statusCode);
  }

  public BadRequestException(HttpStatusCode statusCode, Throwable cause) {
    super(statusCode, cause);
  }
}
