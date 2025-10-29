package com.process.sh4re.dto.assignment.deleteAssignment;

import jakarta.validation.constraints.NotNull;

public record DeleteAssignmentReq(
    @NotNull(message = "과제 ID는 필수 입력값입니다.")
    Long id
) {}