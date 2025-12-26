package com.process.sh4re.domain.unit.presentation.mapper;

import com.process.sh4re.domain.unit.application.data.FixUnitData;
import com.process.sh4re.domain.unit.presentation.dto.FixUnitDto;

public class FixUnitDtoMapper {
    public static FixUnitDto.Response toResponse(FixUnitData.Result result) {
        return FixUnitDto.Response.builder()
                .title(result.title())
                .description(result.description())
                .build();
    }
}
