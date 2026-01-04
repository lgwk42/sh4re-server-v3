package com.process.sh4re.domain.subject.presentation.mapper;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.subject.application.data.AddStudentsToSubjectData;
import com.process.sh4re.domain.subject.presentation.dto.AddStudentsToSubjectDto;

@Component
public class AddStudentsToSubjectDtoMapper {
    private AddStudentsToSubjectDtoMapper() {} // 유틸리티 클래스

    public static AddStudentsToSubjectDto.Response toResponse(AddStudentsToSubjectData.Result result) {
        return AddStudentsToSubjectDto.Response.builder()
                .subjectId(result.subjectId())
                .addedCount(result.addedCount())
                .addedStudentIds(result.addedStudentIds())
                .duplicatedCount(result.duplicatedCount())
                .duplicatedStudentIds(result.duplicatedStudentIds())
                .build();
    }
}
