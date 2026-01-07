package com.process.sh4re.domain.handout.application.mapper;

import com.process.sh4re.domain.handout.application.data.GetHandoutFileAccessData;
import com.process.sh4re.domain.handout.domain.entity.HandoutFile;
import org.springframework.stereotype.Component;

@Component
public class GetHandoutFileAccessDataMapper {
    public GetHandoutFileAccessData.Result toResult(HandoutFile handoutFile, String downloadUrl) {
        return GetHandoutFileAccessData.Result.builder()
                .id(handoutFile.getId())
                .filename(handoutFile.getFilename())
                .contentType(handoutFile.getContentType())
                .size(handoutFile.getSize())
                .downloadUrl(downloadUrl)
                .build();
    }
}
