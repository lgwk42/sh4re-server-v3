package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import org.springframework.stereotype.Component;

@Component
public class UpdateSubjectDataMapper {
    public UpdateSubjectData.Result toResult(Subject subject) {
        return UpdateSubjectData.Result.builder()
                .id(subject.getSubjectId())
                .name(subject.getSubjectName())
                .description(subject.getSubjectDescription())
                .year(getYearFromSubject(subject))
                .grade(subject.getSubjectGrade())
                .build();
    }

    private Integer getYearFromSubject(Subject subject) {
        return subject.getSubjectYear();
    }
}
