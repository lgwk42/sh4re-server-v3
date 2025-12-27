package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.presentation.dto.CreateCodeDto;
import org.springframework.stereotype.Component;

@Component
public class CreateCodeDtoMapper {

    public CreateCodeDto.Response toResponse(CreateCodeData.CreateCodeResult result) {
        return CreateCodeDto.Response.builder()
                .id(result.codeId())
                .title(result.title())
                .language(result.language())
                .description(result.description())
                .build();
    }
}
