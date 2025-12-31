package com.process.sh4re.domain.unit.presentation.vo;

import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.util.List;

@Builder
public record UnitsVo(
        @NotEmpty
        List<UnitVo> units
) {
}
