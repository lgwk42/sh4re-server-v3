package com.process.sh4re.domain.auth.exception.notfound;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class UsernameNotFoundException extends NotFoundException {
    public UsernameNotFoundException() {
        super(AuthStatusCode.USERNAME_NOT_FOUND);
    }

    public UsernameNotFoundException(Throwable cause) {
        super(AuthStatusCode.USERNAME_NOT_FOUND, cause);
    }
}
