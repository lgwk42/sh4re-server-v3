package com.process.sh4re.domain.handout.application.usecase;

import com.process.sh4re.domain.handout.application.data.UpdateHandoutData;
import com.process.sh4re.domain.handout.application.mapper.UpdateHandoutDataMapper;
import com.process.sh4re.domain.handout.domain.entity.Handout;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
@RequiredArgsConstructor
public class UpdateHandoutUseCase {
    private final UpdateHandoutDataMapper updateHandoutDataMapper;

    public UpdateHandoutData.Result updateHandout(UpdateHandoutData.Command command) {
        // TODO: Implement
        Handout handout = new Handout();
        return updateHandoutDataMapper.toResult(handout, Collections.emptyList());
    }
}
