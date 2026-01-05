package com.process.sh4re.domain.common.exception;

import com.process.sh4re.domain.common.statuscode.CommonStatusCode;
import com.process.sh4re.domain.exception.exception.ForbiddenException;

public class PermissionDeniedException extends ForbiddenException {
    public PermissionDeniedException() {
      super(CommonStatusCode.PERMISSION_DENIED);
      }

    public PermissionDeniedException(Throwable cause) {
      super(CommonStatusCode.PERMISSION_DENIED, cause);
    }
}
