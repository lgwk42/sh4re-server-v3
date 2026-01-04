package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.AddClassToSubjectData;
import com.process.sh4re.domain.subject.presentation.dto.AddClassToSubjectDto;
import org.springframework.stereotype.Component;

@Component
public class AddClassToSubjectDtoMapper {
    private AddClassToSubjectDtoMapper() {} // 유틸리티 클래스

    public static AddClassToSubjectDto.Response toResponse(AddClassToSubjectData.Result result) {
        return AddClassToSubjectDto.Response.builder()
                .subjectId(result.subjectId())
                .addedCount(result.addedCount())
                .addedStudentIds(result.addedStudentIds())
                .duplicatedCount(result.duplicatedCount())
                .duplicatedStudentIds(result.duplicatedStudentIds())
                .build();
    }
}
