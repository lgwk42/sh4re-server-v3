package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import org.springframework.stereotype.Component;

@Component
public class UpdateSubjectDataMapper {
    public UpdateSubjectData.Result toResult(Subject subject) {
        return UpdateSubjectData.Result.builder()
                .id(subject.getId())
                .name(subject.getName())
                .description(subject.getDescription())
                .year(getYearFromSubject(subject))
                .grade(subject.getGrade())
                .build();
    }

    private Integer getYearFromSubject(Subject subject) {
        return subject.getYear();
    }
}
