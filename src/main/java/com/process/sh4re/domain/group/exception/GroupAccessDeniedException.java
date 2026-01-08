package com.process.sh4re.domain.group.exception;

import com.process.sh4re.domain.exception.exception.ForbiddenException;
import com.process.sh4re.domain.group.statuscode.GroupStatusCode;

public class GroupAccessDeniedException extends ForbiddenException {
    public GroupAccessDeniedException() {
        super(GroupStatusCode.GROUP_ACCESS_DENIED);
    }
}
