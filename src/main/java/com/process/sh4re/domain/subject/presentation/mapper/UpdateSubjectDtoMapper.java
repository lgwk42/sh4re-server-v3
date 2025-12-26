package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectDto;
import org.springframework.stereotype.Component;

@Component
public class UpdateSubjectDtoMapper {

    public UpdateSubjectDto.Response toResponse(UpdateSubjectData.UpdateSubjectResult result) {
        return UpdateSubjectDto.Response.builder()
                .id(result.id())
                .name(result.name())
                .description(result.description())
                .year(result.year())
                .grade(result.grade())
                .build();
    }
}
