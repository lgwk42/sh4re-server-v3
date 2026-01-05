package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.presentation.dto.UpdateCodeDto;
import org.springframework.stereotype.Component;

@Component
public class UpdateCodeDtoMapper {
    public UpdateCodeDto.Response toResponse(UpdateCodeData.Result result) {
        return UpdateCodeDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .language(result.language().name())
                .description(result.description())
                .subjectId(result.subjectId())
                .build();
    }
}
