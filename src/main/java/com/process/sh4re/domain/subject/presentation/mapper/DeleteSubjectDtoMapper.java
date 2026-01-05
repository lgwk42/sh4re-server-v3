package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.DeleteSubjectData;
import com.process.sh4re.domain.subject.presentation.dto.DeleteSubjectDto;

public class DeleteSubjectDtoMapper {
    private DeleteSubjectDtoMapper() {} // 유틸리티 클래스

    public static DeleteSubjectDto.Response toResponse(DeleteSubjectData.Result result) {
        return DeleteSubjectDto.Response.builder()
                .id(result.id())
                .build();
    }
}
