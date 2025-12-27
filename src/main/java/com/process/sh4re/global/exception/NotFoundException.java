package com.process.sh4re.global.exception;

import org.springframework.http.HttpStatusCode;

public class NotFoundException extends ApplicationException {

  public NotFoundException(String message) {
    super(message);
  }

  public NotFoundException(HttpStatusCode statusCode) {
    super(statusCode);
  }

  public NotFoundException(String message, HttpStatusCode statusCode) {
    super(message, statusCode);
  }

  public NotFoundException(HttpStatusCode statusCode, Throwable cause) {
    super(statusCode, cause);
  }
}
