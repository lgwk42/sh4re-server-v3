package com.process.sh4re.domain.code.exception;

import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.domain.exception.exception.ForbiddenException;

public class CommentAccessForbiddenException extends ForbiddenException {
    public CommentAccessForbiddenException() {
        super(CodeStatusCode.COMMENT_ACCESS_FORBIDDEN);
    }

    public CommentAccessForbiddenException(Throwable cause) {
        super(CodeStatusCode.COMMENT_ACCESS_FORBIDDEN, cause);
    }
}
