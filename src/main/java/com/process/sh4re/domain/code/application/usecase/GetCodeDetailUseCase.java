package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.GetCodeDetailData;
import com.process.sh4re.domain.code.application.mapper.GetCodeDetailDataMapper;
import com.process.sh4re.domain.code.domain.Code;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetCodeDetailUseCase {

    private final GetCodeDetailDataMapper getCodeDetailDataMapper;

    public GetCodeDetailData.GetCodeDetailResult getCodeDetail(GetCodeDetailData.GetCodeDetailCommand command) {
        // logic
        Code code = new Code();
        return getCodeDetailDataMapper.toResult(code);
    }

}
