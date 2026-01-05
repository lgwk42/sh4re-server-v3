package com.process.sh4re.domain.assignment.exception.notfound;

import com.process.sh4re.domain.assignment.statuscode.FileStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class FileNotFoundException extends NotFoundException {
    public FileNotFoundException() {
        super(FileStatusCode.FILE_NOT_FOUND);
    }

    public FileNotFoundException(Throwable cause) {
        super(FileStatusCode.FILE_NOT_FOUND, cause);
    }
}
