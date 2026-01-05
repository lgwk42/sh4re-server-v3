package com.process.sh4re.domain.handout.application.mapper;

import com.process.sh4re.domain.handout.application.data.CreateHandoutFilePresignData;
import com.process.sh4re.domain.handout.domain.entity.HandoutFile;
import org.springframework.stereotype.Component;

@Component
public class CreateHandoutFilePresignDataMapper {
    public CreateHandoutFilePresignData.Result toResult(HandoutFile handoutFile, String uploadUrl) {
        return CreateHandoutFilePresignData.Result.builder()
                .id(handoutFile.getId())
                .title(handoutFile.getName())
                .filename(handoutFile.getName())
                .contentType(handoutFile.getContentType())
                .size(handoutFile.getSize())
                .uploadUrl(uploadUrl)
                .build();
    }
}
