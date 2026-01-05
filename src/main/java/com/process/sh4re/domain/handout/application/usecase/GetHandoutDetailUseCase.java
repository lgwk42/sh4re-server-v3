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

    public GetHandoutDetailData.Result getHandoutDetail(GetHandoutDetailData.Command command) {
        // TODO: Implement
        Handout handout = new Handout();
        return GetHandoutDetailDataMapper.toResult(handout, Collections.emptyList(), null);
    }
}
