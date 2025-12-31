package com.process.sh4re.domain.handout.application.usecase;

import com.process.sh4re.domain.handout.application.data.GetHandoutsListData;
import com.process.sh4re.domain.handout.application.mapper.GetHandoutsListDataMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
@RequiredArgsConstructor
public class GetHandoutsListUseCase {
    private final GetHandoutsListDataMapper getHandoutsListDataMapper;

    public GetHandoutsListData.Result getHandoutsList(GetHandoutsListData.Command command) {
        // TODO: Implement
        Page<?> page = new PageImpl<>(Collections.emptyList());
        return getHandoutsListDataMapper.toResult(page, Collections.emptyList());
    }
}
