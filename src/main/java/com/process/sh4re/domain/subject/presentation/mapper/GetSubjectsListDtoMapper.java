package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.vo.AuthorVo;
import com.process.sh4re.domain.subject.vo.SubjectVo;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class GetSubjectsListDtoMapper {
    public GetSubjectsListDto.Response toResponse(GetSubjectsListData.Result result) {
        return GetSubjectsListDto.Response.builder()
                .data(result.subjects().stream()
                        .map(this::toSubjectVo)
                        .collect(Collectors.toList()))
                .build();
    }

    private SubjectVo toSubjectVo(GetSubjectsListData.SubjectResult subjectResult) {
        return SubjectVo.builder()
                .id(subjectResult.id())
                .name(subjectResult.name())
                .description(subjectResult.description())
                .year(subjectResult.year())
                .grade(subjectResult.grade())
                .createdAt(subjectResult.createdAt())
                .author(toAuthorVo(subjectResult.author()))
                .build();
    }

    private AuthorVo toAuthorVo(GetSubjectsListData.AuthorResult authorResult) {
        if (authorResult == null) {
            return null;
        }
        return AuthorVo.builder()
                .name(authorResult.name())
                .profileUrl(authorResult.profileUrl())
                .build();
    }
}
