package com.process.sh4re.domain.handout.application.mapper;

import com.process.sh4re.domain.handout.application.data.CreateHandoutData;
import com.process.sh4re.domain.handout.domain.entity.Handout;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CreateHandoutDataMapper {

    public CreateHandoutData.Result toResult(Handout handout, List<CreateHandoutData.AttachedFileResult> attachedFiles) {
        return CreateHandoutData.Result.builder()
                .id(handout.getHandOutId())
                .title(handout.getHandOutTitle())
                .description(handout.getHandOutDescription())
                .subjectId(handout.getSubject() != null ? handout.getSubject().getSubjectId() : null)
                .attachedFiles(attachedFiles)
                .build();
    }
}
