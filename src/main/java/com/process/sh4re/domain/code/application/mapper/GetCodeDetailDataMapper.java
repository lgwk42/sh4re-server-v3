package com.process.sh4re.domain.code.application.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.code.application.data.GetCodeDetailData;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.domain.entity.Comment;

@Component
public class GetCodeDetailDataMapper {
    public GetCodeDetailData.Result toResult(Code code, boolean isLiked, List<Comment> comments) {
        return GetCodeDetailData.Result.builder()
                .id(code.getId())
                .title(code.getTitle())
                .description(code.getDescription())
                .code(code.getContent())
                .likeCount(code.getLikeCount())
                .isLiked(isLiked)
                .author(GetCodeDetailData.AuthorInfo.builder()
                        .name(code.getUser() != null ? code.getUser().getName() : "Unknown")
                        .profileUrl(null) // User 엔티티에 profileImage 필드 없음
                        .build())
                .language(code.getLanguage())
                .createdAt(code.getCreatedAt())
                .subject(code.getSubject() != null ?
                        GetCodeDetailData.SubjectInfo.builder()
                                .id(code.getSubject().getId())
                                .name(code.getSubject().getName())
                                .build()
                        : null)
                .comments(comments.stream()
                        .map(comment -> GetCodeDetailData.CommentInfo.builder()
                                .id(comment.getId())
                                .content(comment.getContent())
                                .author(GetCodeDetailData.CommentAuthorInfo.builder()
                                        .id(comment.getUser() != null ? comment.getUser().getId() : null)
                                        .name(comment.getUser() != null ? comment.getUser().getName() : "Unknown")
                                        .profileUrl(null) // User 엔티티에 profileImage 필드 없음
                                        .build())
                                .createdAt(comment.getCreatedAt())
                                .updatedAt(comment.getUpdatedAt())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
}
