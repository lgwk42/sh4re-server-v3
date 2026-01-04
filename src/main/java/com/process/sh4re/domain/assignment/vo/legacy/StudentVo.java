package com.process.sh4re.domain.assignment.vo.legacy;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record StudentVo(
        Long id,
        String name,
        @JsonProperty("student_number")
        Integer studentNumber,
        String status // AssignmentStatus 이용
) {
}
