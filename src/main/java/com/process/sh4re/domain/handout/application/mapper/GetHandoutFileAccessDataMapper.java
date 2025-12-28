package com.process.sh4re.domain.handout.application.mapper;

import com.process.sh4re.domain.handout.application.data.GetHandoutFileAccessData;
import com.process.sh4re.domain.handout.domain.entity.HandoutFile;
import org.springframework.stereotype.Component;

@Component
public class GetHandoutFileAccessDataMapper {

    public GetHandoutFileAccessData.Result toResult(HandoutFile handoutFile, String downloadUrl) {
        return GetHandoutFileAccessData.Result.builder()
                .id(handoutFile.getHandoutFileId())
                .title(handoutFile.getHandoutFileTitle())
                .filename(handoutFile.getHandoutFilename())
                .contentType(handoutFile.getHandoutFileContentType())
                .size(handoutFile.getHandoutFileSize())
                .downloadUrl(downloadUrl)
                .build();
    }
}
