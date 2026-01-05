package com.process.sh4re.domain.assignment.policy;

import com.process.sh4re.domain.assignment.application.data.all.PresignAssignmentData;
import com.process.sh4re.domain.assignment.exception.badrequest.WrongFileSizeException;
import org.springframework.stereotype.Component;

@Component
public class FileUploadPolicy {
    private static final int MAX_FILE_SIZE = 100 * 1024 * 1024;

    public void check(PresignAssignmentData.Command command) {
        if (command.size() == null || command.size() <= 0) {
            throw new WrongFileSizeException();
        }

        if (command.size() > MAX_FILE_SIZE) {
            throw new WrongFileSizeException();
        }
    }
}
