package com.process.sh4re.domain.auth.exception.unauthorized;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.UnAuthorizedException;

public class AuthenticationFailedException extends UnAuthorizedException {

  public AuthenticationFailedException() {
    super(AuthStatusCode.AUTHENTICATION_FAILED);
  }

  public AuthenticationFailedException(Throwable cause) { super(AuthStatusCode.AUTHENTICATION_FAILED, cause); }
}
