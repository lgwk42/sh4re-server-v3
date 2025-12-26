package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectDto;
import org.springframework.stereotype.Component;

@Component
public class CreateSubjectDtoMapper {

    public CreateSubjectDto.Response toResponse(CreateSubjectData.CreateSubjectResult result) {
        return CreateSubjectDto.Response.builder()
                .id(result.id())
                .name(result.name())
                .description(result.description())
                .year(result.year())
                .grade(result.grade())
                .build();
    }
}
