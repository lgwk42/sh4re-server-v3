package com.process.sh4re.domain.user.exception.notfound;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.user.statuscode.UserInfoStatusCode;

public class UserInfoNotFoundException extends NotFoundException {
    public UserInfoNotFoundException() {
        super(UserInfoStatusCode.USER_INFO_STATUS_CODE);
    }

    public UserInfoNotFoundException(Throwable cause) {
        super(UserInfoStatusCode.USER_INFO_STATUS_CODE, cause);
    }
}
