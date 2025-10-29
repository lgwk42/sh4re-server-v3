package com.process.sh4re.exception.exception;

import com.process.sh4re.exception.status_code.StatusCode;

public class CodeException extends ApplicationException {
  public CodeException(StatusCode statusCode) {
    super(statusCode);
  }

  public static CodeException of(StatusCode statusCode) {
    return new CodeException(statusCode);
  }
}