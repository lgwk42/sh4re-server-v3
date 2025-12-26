package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.DeleteSubjectData;
import com.process.sh4re.domain.subject.domain.Subject;
import org.springframework.stereotype.Component;

@Component
public class DeleteSubjectDataMapper {

    public DeleteSubjectData.DeleteSubjectResult toResult(Subject subject) {
        return DeleteSubjectData.DeleteSubjectResult.builder()
                .id(subject.getSubjectId())
                .build();
    }
}
