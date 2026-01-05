package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectDto;

public class CreateSubjectDtoMapper {
    private CreateSubjectDtoMapper() {} // 유틸리티 클래스

    public static CreateSubjectDto.Response toResponse(CreateSubjectData.Result result) {
        return CreateSubjectDto.Response.builder()
                .id(result.id())
                .name(result.name())
                .description(result.description())
                .year(result.year())
                .grade(result.grade())
                .build();
    }
}
