package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.presentation.dto.GetCodesListDto;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class GetCodesListDtoMapper {

    public GetCodesListDto.Response toResponse(GetCodesListData.GetCodesListResult result) {
        return GetCodesListDto.Response.builder()
                .codes(result.codes().stream()
                        .map(this::toCodeDto)
                        .collect(Collectors.toList()))
                .build();
    }

    private GetCodesListDto.CodeDto toCodeDto(GetCodesListData.CodeResult codeResult) {
        return GetCodesListDto.CodeDto.builder()
                .id(codeResult.id())
                .title(codeResult.title())
                .description(codeResult.description())
                .author(toAuthorDto(codeResult.author()))
                .language(codeResult.language())
                .code(codeResult.code())
                .likeCount(codeResult.likeCount())
                .subject(toSubjectDto(codeResult.subject()))
                .createdAt(codeResult.createdAt())
                .updatedAt(codeResult.updatedAt())
                .build();
    }

    private GetCodesListDto.AuthorDto toAuthorDto(GetCodesListData.AuthorResult authorResult) {
        return GetCodesListDto.AuthorDto.builder()
                .id(authorResult.id())
                .name(authorResult.name())
                .profileUrl(authorResult.profileUrl())
                .build();
    }

    private GetCodesListDto.SubjectDto toSubjectDto(GetCodesListData.SubjectResult subjectResult) {
        return GetCodesListDto.SubjectDto.builder()
                .id(subjectResult.id())
                .name(subjectResult.name())
                .build();
    }
}
