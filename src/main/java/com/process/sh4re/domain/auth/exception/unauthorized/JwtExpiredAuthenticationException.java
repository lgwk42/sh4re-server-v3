package com.process.sh4re.domain.auth.exception.unauthorized;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;

public class JwtExpiredAuthenticationException
    extends JwtAuthenticationException {

  public JwtExpiredAuthenticationException(Throwable cause) {
    super("JWT expired", AuthStatusCode.JWT_EXPIRED, cause);
  }
}
