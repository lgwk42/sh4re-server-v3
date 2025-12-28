package com.process.sh4re.domain.handout.application.mapper;

import com.process.sh4re.domain.handout.application.data.DeleteHandoutData;
import org.springframework.stereotype.Component;

@Component
public class DeleteHandoutDataMapper {

    public DeleteHandoutData.Result toResult(Long handoutId) {
        return DeleteHandoutData.Result.builder()
                .id(handoutId)
                .build();
    }
}
