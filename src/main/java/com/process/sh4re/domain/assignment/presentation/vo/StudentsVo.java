package com.process.sh4re.domain.assignment.presentation.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record StudentsVo(
        @NotNull(message = "학생들 정보는 비워둘 수 없습니다.")
        List<StudentVo> students
) {
}
