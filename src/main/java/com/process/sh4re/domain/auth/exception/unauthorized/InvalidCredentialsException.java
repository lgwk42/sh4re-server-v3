package com.process.sh4re.domain.auth.exception.unauthorized;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.UnAuthorizedException;

public class InvalidCredentialsException extends UnAuthorizedException {

  public InvalidCredentialsException() {
    super(AuthStatusCode.INVALID_CREDENTIALS);
  }

  public InvalidCredentialsException(Throwable cause) { super(AuthStatusCode.INVALID_CREDENTIALS, cause); }
}
