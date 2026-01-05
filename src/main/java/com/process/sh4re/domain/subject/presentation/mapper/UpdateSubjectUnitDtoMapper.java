package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectUnitData;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectUnitDto;

public class UpdateSubjectUnitDtoMapper {
    private UpdateSubjectUnitDtoMapper() {} // 유틸리티 클래스

    public static UpdateSubjectUnitDto.Response toResponse(UpdateSubjectUnitData.Result result) {
        return UpdateSubjectUnitDto.Response.builder()
                .title(result.title())
                .description(result.description())
                .orderIndex(result.orderIndex())
                .build();
    }
}
