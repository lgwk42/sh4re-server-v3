package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.CreateSubjectUnitData;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectUnitDto;

public class CreateSubjectUnitDtoMapper {
    private CreateSubjectUnitDtoMapper() {} // 유틸리티 클래스

    public static CreateSubjectUnitDto.Response toResponse(CreateSubjectUnitData.Result result) {
        return CreateSubjectUnitDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .orderIndex(result.orderIndex())
                .build();
    }
}
