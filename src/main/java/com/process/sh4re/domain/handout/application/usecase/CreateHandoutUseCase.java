package com.process.sh4re.domain.handout.application.usecase;

import com.process.sh4re.domain.handout.application.data.CreateHandoutData;
import com.process.sh4re.domain.handout.application.mapper.CreateHandoutDataMapper;
import com.process.sh4re.domain.handout.domain.entity.Handout;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
@RequiredArgsConstructor
public class CreateHandoutUseCase {
    private final CreateHandoutDataMapper createHandoutDataMapper;

    public CreateHandoutData.Result createHandout(CreateHandoutData.Command command) {
        // TODO: Implement
        Handout handout = new Handout();
        return createHandoutDataMapper.toResult(handout, Collections.emptyList());
    }
}
