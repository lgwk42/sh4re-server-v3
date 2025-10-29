package com.process.sh4re.exception.exception;

import lombok.Getter;
import com.process.sh4re.exception.status_code.StatusCode;

@Getter
public class SchoolException extends ApplicationException {
  public SchoolException(StatusCode statusCode) {
    super(statusCode);
  }

  public SchoolException(StatusCode statusCode, Throwable cause) {
    super(statusCode, cause);
  }

  public SchoolException(StatusCode statusCode, String message) {
    super(statusCode, message);
  }
}
