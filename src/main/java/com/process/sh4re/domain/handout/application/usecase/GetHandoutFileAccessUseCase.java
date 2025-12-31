package com.process.sh4re.domain.handout.application.usecase;

import com.process.sh4re.domain.handout.application.data.GetHandoutFileAccessData;
import com.process.sh4re.domain.handout.application.mapper.GetHandoutFileAccessDataMapper;
import com.process.sh4re.domain.handout.domain.entity.HandoutFile;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class GetHandoutFileAccessUseCase {
    private final GetHandoutFileAccessDataMapper getHandoutFileAccessDataMapper;

    @Transactional(readOnly = true)
    public GetHandoutFileAccessData.Result getFileAccessUrl(GetHandoutFileAccessData.Command command) {
        // TODO: Implement file access URL logic
        HandoutFile handoutFile = new HandoutFile();
        String downloadUrl = "";
        return getHandoutFileAccessDataMapper.toResult(handoutFile, downloadUrl);
    }
}
