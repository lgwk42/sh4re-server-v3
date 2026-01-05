package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectDto;

public class UpdateSubjectDtoMapper {
    private UpdateSubjectDtoMapper() {} // 유틸리티 클래스

    public static UpdateSubjectDto.Response toResponse(UpdateSubjectData.Result result) {
        return UpdateSubjectDto.Response.builder()
                .id(result.id())
                .name(result.name())
                .description(result.description())
                .year(result.year())
                .grade(result.grade())
                .build();
    }
}
