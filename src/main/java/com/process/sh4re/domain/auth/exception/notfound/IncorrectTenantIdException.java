package com.process.sh4re.domain.auth.exception.notfound;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class IncorrectTenantIdException extends NotFoundException {
    public IncorrectTenantIdException() {
        super(AuthStatusCode.INCORRECT_TENANT_ID);
    }

    public IncorrectTenantIdException(Throwable cause) {
        super(AuthStatusCode.INCORRECT_TENANT_ID, cause);
    }
}
