package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import org.springframework.stereotype.Component;

@Component
public class CreateSubjectDataMapper {
    public CreateSubjectData.Result toResult(Subject subject) {
        return CreateSubjectData.Result.builder()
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
