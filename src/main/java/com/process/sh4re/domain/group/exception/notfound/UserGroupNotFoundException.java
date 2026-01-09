package com.process.sh4re.domain.group.exception.notfound;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.group.statuscode.UserGroupStatusCode;

public class UserGroupNotFoundException extends NotFoundException {
    public UserGroupNotFoundException() {
        super(UserGroupStatusCode.USER_GROUP_NOT_FOUND);
    }

    public UserGroupNotFoundException(Throwable cause) {
        super(UserGroupStatusCode.USER_GROUP_NOT_FOUND, cause);
    }
}
