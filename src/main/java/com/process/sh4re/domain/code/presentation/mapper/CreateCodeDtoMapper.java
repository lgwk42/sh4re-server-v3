package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.presentation.dto.CreateCodeDto;
import org.springframework.stereotype.Component;

@Component
public class CreateCodeDtoMapper {
    public CreateCodeDto.Response toResponse(CreateCodeData.Result result) {
        return CreateCodeDto.Response.builder()
                .id(result.codeId())
                .title(result.title())
                .language(result.language().name())
                .description(result.description())
                .subjectId(result.subjectId())
                .build();
    }
}
