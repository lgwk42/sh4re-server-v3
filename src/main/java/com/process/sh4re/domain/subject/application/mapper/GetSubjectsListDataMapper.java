package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GetSubjectsListDataMapper {
    public GetSubjectsListData.Result toResult(List<Subject> subjects) {
        return GetSubjectsListData.Result.builder()
                .subjects(subjects.stream()
                        .map(this::toSubjectResult)
                        .collect(Collectors.toList()))
                .build();
    }

    private GetSubjectsListData.SubjectResult toSubjectResult(Subject subject) {
        return GetSubjectsListData.SubjectResult.builder()
                .id(subject.getId())
                .name(subject.getName())
                .description(subject.getDescription())
                .year(getYearFromClassPlacement(subject))
                .grade(subject.getGrade())
                .createdAt(subject.getCreatedAt().toString())
                .author(toAuthorResult(subject))
                .build();
    }

    private GetSubjectsListData.AuthorResult toAuthorResult(Subject subject) {
        if (subject.getUserId() == null) {
            return null;
        }
        return GetSubjectsListData.AuthorResult.builder()
                .name(subject.getUserId().toString())
                .profileUrl(null) // TODO: User 엔티티에 프로필 이미지 필드 추가 필요
                .build();
    }

    private Integer getYearFromClassPlacement(Subject subject) {
        return subject.getYear();
    }
}
