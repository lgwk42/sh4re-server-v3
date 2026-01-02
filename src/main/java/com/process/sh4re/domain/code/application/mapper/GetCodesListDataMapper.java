package com.process.sh4re.domain.code.application.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.domain.entity.Code;

@Component
public class GetCodesListDataMapper {
    public GetCodesListData.GetCodesListResult toResult(List<Code> codes) {
        return GetCodesListData.GetCodesListResult.builder()
                .codes(codes.stream()
                        .map(this::toCodeResult)
                        .collect(Collectors.toList()))
                .build();
    }

    private GetCodesListData.CodeResult toCodeResult(Code code) {
        return GetCodesListData.CodeResult.builder()
                .id(code.getId())
                .title(code.getTitle())
                .description(code.getDescription())
                .author(toAuthorResult(code))
                .language(code.getLanguage())
                .code(code.getContent())
                .likeCount(0) // TODO: 좋아요 수 계산 로직 추가
                .subject(toSubjectResult(code))
                .createdAt(code.getCreatedAt().toString())
                .updatedAt(code.getUpdatedAt())
                .build();
    }

    private GetCodesListData.AuthorResult toAuthorResult(Code code) {
        if (code.getOwnerId() == null) {
            return null;
        }
        return GetCodesListData.AuthorResult.builder()
                .id(code.getOwnerId())
                .name(code.getOwnerId().toString())
                .profileUrl(null) // TODO: User 엔티티에 프로필 이미지 필드 추가 필요
                .build();
    }

    private GetCodesListData.SubjectResult toSubjectResult(Code code) {
        if (code.getSubject() == null) {
            return null;
        }
        return GetCodesListData.SubjectResult.builder()
                .id(code.getSubject().getSubjectId())
                .name(code.getSubject().getSubjectName())
                .build();
    }
}
