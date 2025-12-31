package com.process.sh4re.domain.handout.application.usecase;

import com.process.sh4re.domain.handout.application.data.GetHandoutDetailData;
import com.process.sh4re.domain.handout.application.mapper.GetHandoutDetailDataMapper;
import com.process.sh4re.domain.handout.domain.entity.Handout;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
@RequiredArgsConstructor
public class GetHandoutDetailUseCase {
    private final GetHandoutDetailDataMapper getHandoutDetailDataMapper;

    public GetHandoutDetailData.Result getHandoutDetail(GetHandoutDetailData.Command command) {
        // TODO: Implement
        Handout handout = new Handout();
        return getHandoutDetailDataMapper.toResult(handout, Collections.emptyList(), null);
    }
}
