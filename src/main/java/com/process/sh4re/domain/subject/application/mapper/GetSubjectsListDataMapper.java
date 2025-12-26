package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.domain.Subject;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GetSubjectsListDataMapper {

    public GetSubjectsListData.GetSubjectsListResult toResult(List<Subject> subjects) {
        return GetSubjectsListData.GetSubjectsListResult.builder()
                .subjects(subjects.stream()
                        .map(this::toSubjectResult)
                        .collect(Collectors.toList()))
                .build();
    }

    private GetSubjectsListData.SubjectResult toSubjectResult(Subject subject) {
        return GetSubjectsListData.SubjectResult.builder()
                .id(subject.getSubjectId())
                .name(subject.getSubjectName())
                .description(subject.getSubjectDescription())
                .year(getYearFromClassPlacement(subject))
                .grade(subject.getSubjectGrade())
                .createdAt(subject.getSubjectCreatedAt().toString())
                .author(toAuthorResult(subject))
                .build();
    }

    private GetSubjectsListData.AuthorResult toAuthorResult(Subject subject) {
        if (subject.getUser() == null) {
            return null;
        }
        return GetSubjectsListData.AuthorResult.builder()
                .name(subject.getUser().getUserName())
                .profileUrl(null) // TODO: User 엔티티에 프로필 이미지 필드 추가 필요
                .build();
    }

    private Integer getYearFromClassPlacement(Subject subject) {
        if (subject.getClassPlacement() == null) {
            return null;
        }
        // TODO: ClassPlacement에서 year 필드를 가져오는 로직 구현 필요
        // 현재는 ClassPlacement에 school year 필드가 없음 null 반환
        return null;
    }
}
