package com.process.sh4re.domain.handout.application.mapper;

import com.process.sh4re.domain.handout.application.data.GetHandoutsListData;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetHandoutsListDataMapper {

    public GetHandoutsListData.Result toResult(Page<?> page, List<GetHandoutsListData.HandoutInfo> handoutInfos) {
        return GetHandoutsListData.Result.builder()
                .content(handoutInfos)
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();
    }
}
