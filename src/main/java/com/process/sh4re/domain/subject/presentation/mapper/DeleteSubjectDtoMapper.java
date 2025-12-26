package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.DeleteSubjectData;
import com.process.sh4re.domain.subject.presentation.dto.DeleteSubjectDto;
import org.springframework.stereotype.Component;

@Component
public class DeleteSubjectDtoMapper {

    public DeleteSubjectDto.Response toResponse(DeleteSubjectData.DeleteSubjectResult result) {
        return DeleteSubjectDto.Response.builder()
                .id(result.id())
                .build();
    }
}
