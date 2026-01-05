package com.process.sh4re.domain.auth.exception.unauthorized;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import org.springframework.security.core.AuthenticationException;

@Getter
public abstract class JwtAuthenticationException
    extends AuthenticationException {

  private final StatusCode statusCode;

  protected JwtAuthenticationException(String msg, StatusCode code, Throwable cause) {
    super(msg, cause);
    this.statusCode = code;
  }
}
