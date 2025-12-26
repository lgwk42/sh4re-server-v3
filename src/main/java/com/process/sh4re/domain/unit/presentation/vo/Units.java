package com.process.sh4re.domain.unit.presentation.vo;

import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.util.List;

@Builder
public record Units(
        @NotEmpty
        List<Unit> units
) {
}
