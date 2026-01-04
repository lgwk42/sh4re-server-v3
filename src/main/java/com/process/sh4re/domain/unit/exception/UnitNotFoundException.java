package com.process.sh4re.domain.unit.exception;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.unit.statuscode.UnitStatusCode;

public class UnitNotFoundException extends NotFoundException {
    public UnitNotFoundException() {
      super(UnitStatusCode.DAEHYEON_4_GO);
      }

    public UnitNotFoundException(Throwable cause) {
      super(UnitStatusCode.DAEHYEON_4_GO, cause);
    }
}
