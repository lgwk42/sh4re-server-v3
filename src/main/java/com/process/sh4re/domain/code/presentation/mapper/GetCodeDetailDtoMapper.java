package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.GetCodeDetailData;
import com.process.sh4re.domain.code.presentation.dto.GetCodeDetailDto;
import com.process.sh4re.domain.code.vo.AuthorVo;
import com.process.sh4re.domain.code.vo.CommentAuthorVo;
import com.process.sh4re.domain.code.vo.CommentVo;
import com.process.sh4re.domain.code.vo.SubjectVo;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class GetCodeDetailDtoMapper {
    public GetCodeDetailDto.Response toResponse(GetCodeDetailData.GetCodeDetailResult result) {
        return GetCodeDetailDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .description(result.description())
                .code(result.code())
                .likeCount(result.likeCount())
                .isLiked(result.isLiked())
                .author(toAuthorVo(result.author()))
                .language(result.language())
                .createdAt(result.createdAt())
                .subject(toSubjectVo(result.subject()))
                .comments(result.comments().stream()
                        .map(this::toCommentVo)
                        .collect(Collectors.toList()))
                .build();
    }

    private AuthorVo toAuthorVo(GetCodeDetailData.AuthorInfo authorInfo) {
        return AuthorVo.builder()
                .name(authorInfo.name())
                .profileUrl(authorInfo.profileUrl())
                .build();
    }

    private SubjectVo toSubjectVo(GetCodeDetailData.SubjectInfo subjectInfo) {
        return SubjectVo.builder()
                .id(subjectInfo.id())
                .name(subjectInfo.name())
                .build();
    }

    private CommentVo toCommentVo(GetCodeDetailData.CommentInfo commentInfo) {
        return CommentVo.builder()
                .id(commentInfo.id())
                .content(commentInfo.content())
                .author(toCommentAuthorVo(commentInfo.author()))
                .createdAt(commentInfo.createdAt())
                .updatedAt(commentInfo.updatedAt())
                .build();
    }

    private CommentAuthorVo toCommentAuthorVo(GetCodeDetailData.CommentAuthorInfo authorInfo) {
        return CommentAuthorVo.builder()
                .id(authorInfo.id())
                .name(authorInfo.name())
                .profileUrl(authorInfo.profileUrl())
                .build();
    }

}
