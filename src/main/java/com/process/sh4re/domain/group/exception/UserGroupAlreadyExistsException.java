package com.process.sh4re.domain.group.exception;

import com.process.sh4re.domain.exception.exception.ConflictException;
import com.process.sh4re.domain.group.statuscode.GroupStatusCode;

public class UserGroupAlreadyExistsException extends ConflictException {
    public UserGroupAlreadyExistsException() {
        super(GroupStatusCode.USER_GROUP_ALREADY_EXISTS_EXCEPTION);
    }
}
