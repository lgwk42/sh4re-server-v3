package com.process.sh4re.domain.assignment.dto;

import com.process.sh4re.domain.assignment.domain.Assignment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Map;

@Builder
public record GetAssignmentResponse(
    @NotNull(message = "과목 아이디은 필수 반환값입니다.")
    Long subjectId,
    @NotBlank(message = "제목은 필수 반환값입니다.")
    String title,
    @NotBlank(message = "설명은 필수 반환값입니다.")
    String description,
    @NotBlank(message = "입력 예제은 필수 반환값입니다.")
    String inputExample,
    @NotBlank(message = "출력 예제은 필수 반환값입니다.")
    String outputExample,
    @NotNull(message = "마감기한은 필수 반환값입니다.")
    LocalDate deadline,
    @NotNull(message = "단원 아이디은 필수 반환값입니다.")
    Long unitId
) {
    public static GetAssignmentResponse from(Map<Assignment, LocalDate> response) {
        Map.Entry<Assignment, LocalDate> entry = response.entrySet().iterator().next();
        Assignment assignment = entry.getKey();
        LocalDate deadline = entry.getValue();

        return GetAssignmentResponse.builder()
                .subjectId(assignment.getSubject().getId())
                .title(assignment.getTitle())
                .description(assignment.getDescription())
                .inputExample(assignment.getInputExample())
                .outputExample(assignment.getOutputExample())
                .deadline(deadline)
                .unitId(assignment.getUnit().getId())
                .build();
    }
}