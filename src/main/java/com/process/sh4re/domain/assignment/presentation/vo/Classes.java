package com.process.sh4re.domain.assignment.presentation.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record Classes(
        @NotNull(message = "클래스는 비워있을 수 없습니다.")
        List<Class> classes
) {}
