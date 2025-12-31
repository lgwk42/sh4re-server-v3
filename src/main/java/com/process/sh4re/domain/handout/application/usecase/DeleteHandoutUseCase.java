package com.process.sh4re.domain.handout.application.usecase;

import com.process.sh4re.domain.handout.application.data.DeleteHandoutData;
import com.process.sh4re.domain.handout.application.mapper.DeleteHandoutDataMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteHandoutUseCase {
    private final DeleteHandoutDataMapper deleteHandoutDataMapper;

    public DeleteHandoutData.Result deleteHandout(DeleteHandoutData.Command command) {
        // TODO: Implement
        return deleteHandoutDataMapper.toResult(0L);
    }
}
