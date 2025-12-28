package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.DeleteSubjectData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import org.springframework.stereotype.Component;

@Component
public class DeleteSubjectDataMapper {

    public DeleteSubjectData.Result toResult(Subject subject) {
        return DeleteSubjectData.Result.builder()
                .id(subject.getSubjectId())
                .build();
    }
}
