package com.process.sh4re.global.exception;

import org.springframework.http.HttpStatusCode;

public class UnAuthorizedException extends ApplicationException {

  public UnAuthorizedException(String message) {
    super(message);
  }

  public UnAuthorizedException(HttpStatusCode statusCode) {
    super(statusCode);
  }

  public UnAuthorizedException(String message, HttpStatusCode statusCode) {
    super(message, statusCode);
  }

  public UnAuthorizedException(HttpStatusCode statusCode, Throwable cause) {
    super(statusCode, cause);
  }
}
