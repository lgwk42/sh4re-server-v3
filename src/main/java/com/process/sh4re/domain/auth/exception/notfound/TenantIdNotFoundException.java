package com.process.sh4re.domain.auth.exception.notfound;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.common.exception.NotFoundException;

public class TenantIdNotFoundException extends NotFoundException {
    public TenantIdNotFoundException() {
        super(AuthStatusCode.TENANT_ID_NOT_FOUND);
    }

    public TenantIdNotFoundException(Throwable cause) {
        super(AuthStatusCode.TENANT_ID_NOT_FOUND, cause);
    }
}
