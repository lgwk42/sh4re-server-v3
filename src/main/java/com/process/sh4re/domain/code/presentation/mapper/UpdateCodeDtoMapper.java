package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.presentation.dto.UpdateCodeDto;
import org.springframework.stereotype.Component;

@Component
public class UpdateCodeDtoMapper {

    public UpdateCodeDto.Response toResponse(UpdateCodeData.UpdateCodeResult result) {
        return UpdateCodeDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .language(result.language())
                .description(result.description())
                .build();
    }
}
