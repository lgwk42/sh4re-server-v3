package com.process.sh4re.domain.unit.presentation.mapper;

import com.process.sh4re.domain.unit.application.data.CreateUnitData;
import com.process.sh4re.domain.unit.presentation.dto.CreateUnitDto;
import org.springframework.stereotype.Component;

@Component
public class CreateUnitDtoMapper {
    public static CreateUnitDto.Response toResponse(CreateUnitData.Result result) {
        return CreateUnitDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .build();
    }
}
