package com.process.sh4re.domain.group.exception.notfound;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.group.statuscode.GroupStatusCode;

public class GroupNotFoundException extends NotFoundException {
    public GroupNotFoundException() {
        super(GroupStatusCode.GROUP_NOT_FOUND);
    }

    public GroupNotFoundException(Throwable cause) {
        super(GroupStatusCode.GROUP_NOT_FOUND, cause);
    }
}
