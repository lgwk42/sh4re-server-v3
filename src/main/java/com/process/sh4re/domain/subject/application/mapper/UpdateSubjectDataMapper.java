package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.domain.Subject;
import org.springframework.stereotype.Component;

@Component
public class UpdateSubjectDataMapper {

    public UpdateSubjectData.UpdateSubjectResult toResult(Subject subject) {
        return UpdateSubjectData.UpdateSubjectResult.builder()
                .id(subject.getSubjectId())
                .name(subject.getSubjectName())
                .description(subject.getSubjectDescription())
                .year(getYearFromSubject(subject))
                .grade(subject.getSubjectGrade())
                .build();
    }

    private Integer getYearFromSubject(Subject subject) {
        if (subject.getClassPlacement() == null) {
            return null;
        }
        // TODO: ClassPlacement에서 year 필드 추가 필요
        return null;
    }
}
