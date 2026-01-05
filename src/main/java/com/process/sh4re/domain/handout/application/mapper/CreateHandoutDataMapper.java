package com.process.sh4re.domain.handout.application.mapper;

import com.process.sh4re.domain.handout.application.data.CreateHandoutData;
import com.process.sh4re.domain.handout.domain.entity.Handout;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CreateHandoutDataMapper {
    public CreateHandoutData.Result toResult(Handout handout, List<CreateHandoutData.AttachedFileResult> attachedFiles) {
        return CreateHandoutData.Result.builder()
                .id(handout.getId())
                .title(handout.getTitle())
                .description(handout.getDescription())
                .subjectId(handout.getSubject() != null ? handout.getSubject().getId() : null)
                .attachedFiles(attachedFiles)
                .build();
    }
}
