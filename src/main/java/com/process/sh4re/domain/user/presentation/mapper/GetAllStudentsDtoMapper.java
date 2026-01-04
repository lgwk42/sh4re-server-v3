package com.process.sh4re.domain.user.presentation.mapper;

import com.process.sh4re.domain.user.application.data.GetAllStudentsData;
import com.process.sh4re.domain.user.presentation.dto.GetAllStudentsDto;

public class GetAllStudentsDtoMapper {

    private GetAllStudentsDtoMapper() {}

    public static GetAllStudentsDto.Response toResponse(GetAllStudentsData.Result result) {
        return GetAllStudentsDto.Response.builder()
            .students(result.students())
            .build();
    }
}
