package com.process.sh4re.domain.auth.exception.unauthorized;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.UnAuthorizedException;

public class TokenExpiredException extends UnAuthorizedException {

  public TokenExpiredException() {
    super(AuthStatusCode.JWT_EXPIRED);
  }

  public TokenExpiredException(Throwable cause) { super(AuthStatusCode.JWT_EXPIRED, cause); }
}
