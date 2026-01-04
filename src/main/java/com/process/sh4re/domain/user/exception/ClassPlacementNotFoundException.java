package com.process.sh4re.domain.user.exception;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.user.statuscode.UserStatusCode;

public class ClassPlacementNotFoundException extends NotFoundException {
    public ClassPlacementNotFoundException() {
      super(UserStatusCode.CLASS_PLACEMENT_NOT_FOUND);
      }

    public ClassPlacementNotFoundException(Throwable cause) {
      super(UserStatusCode.CLASS_PLACEMENT_NOT_FOUND, cause);
    }
}
