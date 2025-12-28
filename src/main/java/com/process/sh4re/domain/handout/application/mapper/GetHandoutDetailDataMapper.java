package com.process.sh4re.domain.handout.application.mapper;

import com.process.sh4re.domain.handout.application.data.GetHandoutDetailData;
import com.process.sh4re.domain.handout.domain.entity.Handout;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetHandoutDetailDataMapper {

    public static GetHandoutDetailData.Result toResult(Handout handout, List<GetHandoutDetailData.AttachedFileInfo> attachedFiles, GetHandoutDetailData.SubjectInfo subjectInfo) {
        return GetHandoutDetailData.Result.builder()
                .id(handout.getHandOutId())
                .title(handout.getHandOutTitle())
                .description(handout.getHandOutDescription())
                .attachedFiles(attachedFiles)
//                .authorId(handout.getUser() != null ? handout.getUser().getUserId() : null)
                .createdAt(handout.getHandOutCreatedAt())
                .updatedAt(handout.getHandOutUpdatedAt())
                .subject(subjectInfo)
                .build();
    }
}
