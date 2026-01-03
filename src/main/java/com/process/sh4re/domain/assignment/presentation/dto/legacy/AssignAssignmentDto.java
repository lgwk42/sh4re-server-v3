package com.process.sh4re.domain.assignment.presentation.dto.legacy;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.legacy.AssignAssignmentData;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public class AssignAssignmentDto {
    public record Request(
            @JsonProperty("class_number")
            @NotNull(message = "반 번호는 필수입니다.")
            Integer classNumber,
            @NotNull(message = "마감일은 필수입니다.")
            Date deadline
    ) {
        public AssignAssignmentData.Command toCommand() {
            return AssignAssignmentData.Command.builder()
                    .classNumber(classNumber)
                    .deadline(deadline)
                    .build();
        }
    }
}
