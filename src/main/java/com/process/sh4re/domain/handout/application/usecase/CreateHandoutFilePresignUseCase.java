package com.process.sh4re.domain.handout.application.usecase;

import com.process.sh4re.domain.handout.application.data.CreateHandoutFilePresignData;
import com.process.sh4re.domain.handout.application.mapper.CreateHandoutFilePresignDataMapper;
import com.process.sh4re.domain.handout.domain.entity.HandoutFile;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class CreateHandoutFilePresignUseCase {
    private final CreateHandoutFilePresignDataMapper createHandoutFilePresignDataMapper;

    @Transactional
    public CreateHandoutFilePresignData.Result createPresignedUrl(CreateHandoutFilePresignData.Command command) {
        // TODO: Implement file presign logic
        HandoutFile handoutFile = new HandoutFile();
        String uploadUrl = "";
        return createHandoutFilePresignDataMapper.toResult(handoutFile, uploadUrl);
    }
}
