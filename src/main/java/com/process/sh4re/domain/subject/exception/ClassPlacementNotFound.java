package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.global.exception.NotFoundException;
import org.springframework.http.HttpStatusCode;

public class ClassPlacementNotFound extends NotFoundException {
  private static final String message = "학반 정보가 존재하지 않습니다.";

  public ClassPlacementNotFound() {
    super(message);
  }

  public ClassPlacementNotFound(String message) {
    super(message);
  }

  public ClassPlacementNotFound(HttpStatusCode statusCode) {
    super(statusCode);
  }

  public ClassPlacementNotFound(String message, HttpStatusCode statusCode) {
    super(message, statusCode);
  }

  public ClassPlacementNotFound(HttpStatusCode statusCode, Throwable cause) {
    super(statusCode, cause);
  }
}
