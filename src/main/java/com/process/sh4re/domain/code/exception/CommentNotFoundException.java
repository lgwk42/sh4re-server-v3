package com.process.sh4re.domain.code.exception;

import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class CommentNotFoundException extends NotFoundException {
    public CommentNotFoundException() {
        super(CodeStatusCode.COMMENT_NOT_FOUND);
    }

    public CommentNotFoundException(Throwable cause) {
        super(CodeStatusCode.COMMENT_NOT_FOUND, cause);
    }
}
