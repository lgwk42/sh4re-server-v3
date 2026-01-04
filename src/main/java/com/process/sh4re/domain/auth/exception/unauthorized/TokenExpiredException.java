package com.process.sh4re.domain.auth.exception.unauthorized;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.UnAuthorizedException;

public class TokenExpiredException extends UnAuthorizedException {

  public TokenExpiredException() {
    super(AuthStatusCode.EXPIRED_JWT);
  }

  public TokenExpiredException(Throwable cause) { super(AuthStatusCode.EXPIRED_JWT, cause); }
}
