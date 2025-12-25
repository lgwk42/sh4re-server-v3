package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.GetCodeDetailData;
import com.process.sh4re.domain.code.presentation.dto.GetCodeDetailDto;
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
                .author(toAuthorDto(result.author()))
                .language(result.language())
                .createdAt(result.createdAt())
                .subject(toSubjectDto(result.subject()))
                .comments(result.comments().stream()
                        .map(this::toCommentDto)
                        .collect(Collectors.toList()))
                .build();
    }

    private GetCodeDetailDto.AuthorDto toAuthorDto(GetCodeDetailData.AuthorInfo authorInfo) {
        return GetCodeDetailDto.AuthorDto.builder()
                .name(authorInfo.name())
                .profileUrl(authorInfo.profileUrl())
                .build();
    }

    private GetCodeDetailDto.SubjectDto toSubjectDto(GetCodeDetailData.SubjectInfo subjectInfo) {
        return GetCodeDetailDto.SubjectDto.builder()
                .id(subjectInfo.id())
                .name(subjectInfo.name())
                .build();
    }

    private GetCodeDetailDto.CommentDto toCommentDto(GetCodeDetailData.CommentInfo commentInfo) {
        return GetCodeDetailDto.CommentDto.builder()
                .id(commentInfo.id())
                .content(commentInfo.content())
                .author(toCommentAuthorDto(commentInfo.author()))
                .createdAt(commentInfo.createdAt())
                .updatedAt(commentInfo.updatedAt())
                .build();
    }

    private GetCodeDetailDto.CommentAuthorDto toCommentAuthorDto(GetCodeDetailData.CommentAuthorInfo authorInfo) {
        return GetCodeDetailDto.CommentAuthorDto.builder()
                .id(authorInfo.id())
                .name(authorInfo.name())
                .profileUrl(authorInfo.profileUrl())
                .build();
    }

}
