package com.process.sh4re.domain.assignment.presentation.dto.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.FixAssignAssignmentData;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public class FixAssignAssignmentDto {
    public record Request(
            @NotNull(message = "마감기한은 필수 입력값입니다.")
            Date deadline
    ) {
        public FixAssignAssignmentData.Command toCommand() {
            return FixAssignAssignmentData.Command.builder()
                    .deadline(deadline)
                    .build();
        }
    }
}
