package com.process.sh4re.domain.assignment.dto;

import com.process.sh4re.domain.assignment.domain.Assignment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record CreateAssignmentResponse(
        @NotNull(message = "과제 아이디는 필수 반환값 입니다.")
        Long assignmentId,

        @NotBlank(message = "과제 제목는 필수 반환값 입니다.")
        String assignmentTitle
) {
    public static CreateAssignmentResponse from(Assignment assignment) {
        return CreateAssignmentResponse.builder()
                .assignmentId(assignment.getAssignmentId())
                .assignmentTitle(assignment.getAssignmentTitle())
                .build();
    }
}