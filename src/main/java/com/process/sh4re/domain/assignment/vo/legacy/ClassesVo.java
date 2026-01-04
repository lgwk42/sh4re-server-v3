package com.process.sh4re.domain.assignment.vo.legacy;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record ClassesVo(
        @NotNull(message = "클래스는 비워있을 수 없습니다.")
        List<ClassVo> classes
) {}
