package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.DeleteCodeData;
import com.process.sh4re.domain.code.presentation.dto.DeleteCodeDto;
import org.springframework.stereotype.Component;

@Component
public class DeleteCodeDtoMapper {

    public DeleteCodeDto.Response toResponse(DeleteCodeData.DeleteCodeResult result) {
        return DeleteCodeDto.Response.builder()
                .id(result.id())
                .build();
    }
}
