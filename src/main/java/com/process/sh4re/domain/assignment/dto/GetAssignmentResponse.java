package com.process.sh4re.domain.assignment.dto;

import com.process.sh4re.domain.assignment.domain.Assignment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDate;
import java.util.Map;

@Builder
public record GetAssignmentResponse(
    @NotNull(message = "과목 아이디은 필수 반환값입니다.")
    Long subjectId,
    @NotBlank(message = "제목은 필수 반환값입니다.")
    String assignmentTitle,
    @NotBlank(message = "설명은 필수 반환값입니다.")
    String assignmentDescription,
    @NotBlank(message = "입력 예제은 필수 반환값입니다.")
    String assignmentInputExample,
    @NotBlank(message = "출력 예제은 필수 반환값입니다.")
    String assignmentOutputExample,
    @NotNull(message = "마감기한은 필수 반환값입니다.")
    LocalDate assignmentDeadline,
    @NotNull(message = "단원 아이디은 필수 반환값입니다.")
    Long unitId
) {
    public static GetAssignmentResponse from(Map<Assignment, LocalDate> response) {
        Map.Entry<Assignment, LocalDate> entry = response.entrySet().iterator().next();
        Assignment assignment = entry.getKey();
        LocalDate deadline = entry.getValue();

        return GetAssignmentResponse.builder()
                .subjectId(assignment.getAssignmentSubject().getSubjectId())
                .assignmentTitle(assignment.getAssignmentTitle())
                .assignmentDescription(assignment.getAssignmentDescription())
                .assignmentInputExample(assignment.getAssignmentInputExample())
                .assignmentOutputExample(assignment.getAssignmentOutputExample())
                .assignmentDeadline(deadline)
                .unitId(assignment.getAssignmentUnit().getUnitId())
                .build();
    }
}