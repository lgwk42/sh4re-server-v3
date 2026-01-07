package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.presentation.dto.GetCodesListDto;
import com.process.sh4re.domain.code.vo.AuthorVo;
import com.process.sh4re.domain.code.vo.CodeVo;
import com.process.sh4re.domain.code.vo.SubjectVo;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class GetCodesListDtoMapper {
    public GetCodesListDto.Response toResponse(GetCodesListData.Result result) {
        return GetCodesListDto.Response.builder()
                .codes(result.codes().stream()
                        .map(this::toCodeVo)
                        .collect(Collectors.toList()))
                .hasNext(result.hasNext())
                .lastId(result.lastId())
                .build();
    }

    private CodeVo toCodeVo(GetCodesListData.Code codeResult) {
        return CodeVo.builder()
                .id(codeResult.id())
                .title(codeResult.title())
                .description(codeResult.description())
                .author(toAuthorVo(codeResult.author()))
                .language(codeResult.language().name())
                .code(codeResult.code())
                .likeCount(codeResult.likeCount())
                .subject(toSubjectVo(codeResult.subject()))
                .createdAt(codeResult.createdAt())
                .updatedAt(codeResult.updatedAt())
                .build();
    }

    private AuthorVo toAuthorVo(GetCodesListData.Author authorResult) {
        return AuthorVo.builder()
                .id(authorResult.id())
                .name(authorResult.name())
                .profileUrl(authorResult.profileUrl())
                .build();
    }

    private SubjectVo toSubjectVo(GetCodesListData.Subject subjectResult) {
        return SubjectVo.builder()
                .id(subjectResult.id())
                .name(subjectResult.name())
                .build();
    }
}
