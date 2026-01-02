package com.process.sh4re.domain.code.application.usecase;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.code.application.data.GetCodeDetailData;
import com.process.sh4re.domain.code.application.mapper.GetCodeDetailDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class GetCodeDetailUseCase {
    private final GetCodeDetailDataMapper getCodeDetailDataMapper;

    public GetCodeDetailData.GetCodeDetailResult getCodeDetail(GetCodeDetailData.GetCodeDetailCommand command) {
        // logic
        Code code = Code.builder().build();
        return getCodeDetailDataMapper.toResult(code);
    }

}
