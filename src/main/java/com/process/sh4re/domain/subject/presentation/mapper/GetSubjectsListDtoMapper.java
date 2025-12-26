package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class GetSubjectsListDtoMapper {

    public GetSubjectsListDto.Response toResponse(GetSubjectsListData.GetSubjectsListResult result) {
        return GetSubjectsListDto.Response.builder()
                .data(result.subjects().stream()
                        .map(this::toSubjectDto)
                        .collect(Collectors.toList()))
                .build();
    }

    private GetSubjectsListDto.SubjectDto toSubjectDto(GetSubjectsListData.SubjectResult subjectResult) {
        return GetSubjectsListDto.SubjectDto.builder()
                .id(subjectResult.id())
                .name(subjectResult.name())
                .description(subjectResult.description())
                .year(subjectResult.year())
                .grade(subjectResult.grade())
                .createdAt(subjectResult.createdAt())
                .author(toAuthorDto(subjectResult.author()))
                .build();
    }

    private GetSubjectsListDto.AuthorDto toAuthorDto(GetSubjectsListData.AuthorResult authorResult) {
        if (authorResult == null) {
            return null;
        }
        return GetSubjectsListDto.AuthorDto.builder()
                .name(authorResult.name())
                .profileUrl(authorResult.profileUrl())
                .build();
    }
}
