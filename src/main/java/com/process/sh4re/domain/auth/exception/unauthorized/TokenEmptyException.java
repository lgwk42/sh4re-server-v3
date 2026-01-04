package com.process.sh4re.domain.auth.exception.unauthorized;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.UnAuthorizedException;

public class TokenEmptyException extends UnAuthorizedException {

  public TokenEmptyException() {
    super(AuthStatusCode.EMPTY_JWT);
  }

  public TokenEmptyException(Throwable cause) { super(AuthStatusCode.EMPTY_JWT, cause); }
}
