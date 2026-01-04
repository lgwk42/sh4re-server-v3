package com.process.sh4re.domain.auth.exception.unauthorized;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.UnAuthorizedException;

public class TokenInvalidException extends UnAuthorizedException {

  public TokenInvalidException() {
    super(AuthStatusCode.INVALID_JWT);
  }

  public TokenInvalidException(Throwable cause) { super(AuthStatusCode.INVALID_JWT, cause); }
}
