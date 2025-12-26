package com.process.sh4re.domain.handout.presentation.mapper;

import com.process.sh4re.domain.handout.application.data.DeleteHandoutData;
import com.process.sh4re.domain.handout.presentation.dto.DeleteHandoutDto;
import org.springframework.stereotype.Component;

@Component
public class DeleteHandoutDtoMapper {

    public DeleteHandoutDto.Response toResponse(DeleteHandoutData.Result result) {
        return DeleteHandoutDto.Response.builder()
                .id(result.id())
                .build();
    }
}
