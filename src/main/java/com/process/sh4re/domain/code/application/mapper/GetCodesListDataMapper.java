package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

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
                .id(code.getCodeId())
                .title(code.getCodeTitle())
                .description(code.getCodeDescription())
                .author(toAuthorResult(code))
                .language(code.getCodeLanguage())
                .code(code.getCodeBodyCode())
                .likeCount(0) // TODO: 좋아요 수 계산 로직 추가
                .subject(toSubjectResult(code))
                .createdAt(code.getCodeCreatedAt().toString())
                .updatedAt(code.getCodeUpdatedAt())
                .build();
    }

    private GetCodesListData.AuthorResult toAuthorResult(Code code) {
        if (code.getUserId() == null) {
            return null;
        }
        return GetCodesListData.AuthorResult.builder()
                .id(code.getUserId())
                .name(code.getUserId().toString())
                .profileUrl(null) // TODO: User 엔티티에 프로필 이미지 필드 추가 필요
                .build();
    }

    private GetCodesListData.SubjectResult toSubjectResult(Code code) {
        if (code.getAssignment() == null || code.getAssignment().getAssignmentSubject() == null) {
            return null;
        }
        return GetCodesListData.SubjectResult.builder()
                .id(code.getAssignment().getAssignmentSubject().getSubjectId())
                .name(code.getAssignment().getAssignmentSubject().getSubjectName())
                .build();
    }
}
