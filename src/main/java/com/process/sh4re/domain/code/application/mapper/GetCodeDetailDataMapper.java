package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.GetCodeDetailData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class GetCodeDetailDataMapper {
    public GetCodeDetailData.GetCodeDetailResult toResult(Code code) {
        // logic - 실제 구현 시 code 엔티티에서 데이터 추출
        return GetCodeDetailData.GetCodeDetailResult.builder()
                .id(code.getCodeId())
                .title(code.getCodeTitle())
                .description(code.getCodeDescription())
                .code(code.getCodeBodyCode())
                .likeCount(1)
                .isLiked(true)
                .author(GetCodeDetailData.AuthorInfo.builder()
                        .name(code.getUserId().toString())
                        .profileUrl("https://profile") // TODO: edit user entity
                        .build())
                .language(code.getCodeLanguage())
                .createdAt(code.getCodeCreatedAt().toString())
                .subject(GetCodeDetailData.SubjectInfo.builder() // no subject in my project ㅠ
                        .id(1L)
                        .name("Mathematics")
                        .build())
                .comments(List.of(
                        GetCodeDetailData.CommentInfo.builder() // TODO: make comment entity
                                .id(1L)
                                .content("Great code!")
                                .author(GetCodeDetailData.CommentAuthorInfo.builder()
                                        .id(1L)
                                        .name("Jane Smith")
                                        .profileUrl("https://profile")
                                        .build())
                                .createdAt(LocalDateTime.now())
                                .updatedAt(LocalDateTime.now())
                                .build()
                ))
                .build();
    }

}
