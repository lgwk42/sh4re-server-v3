package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GetCodesListDataMapper {
    public GetCodesListData.Result toResult(Slice<Code> codes) {
        List<GetCodesListData.Code> codeList = codes.stream()
                .map(this::toCodeResult)
                .collect(Collectors.toList());
        
        Long lastId = codeList.isEmpty() ? null : codeList.get(codeList.size() - 1).id();
        
        return GetCodesListData.Result.builder()
                .codes(codeList)
                .hasNext(codes.hasNext())
                .lastId(lastId)
                .build();
    }

    private GetCodesListData.Code toCodeResult(Code code) {
        return GetCodesListData.Code.builder()
                .id(code.getId())
                .title(code.getTitle())
                .description(code.getDescription())
                .author(toAuthorResult(code))
                .language(code.getLanguage())
                .code(code.getContent())
                .likeCount(code.getLikeCount())
                .subject(toSubjectResult(code))
                .createdAt(code.getCreatedAt())
                .updatedAt(code.getUpdatedAt())
                .build();
    }

    private GetCodesListData.Author toAuthorResult(Code code) {
        if (code.getUser() == null) {
            return null;
        }
        return GetCodesListData.Author.builder()
                .id(code.getUser().getId())
                .name(code.getUser().getName())
                .profileUrl(null) // User 엔티티에 profileImage 필드 없음
                .build();
    }

    private GetCodesListData.Subject toSubjectResult(Code code) {
        if (code.getSubject() == null) {
            return null;
        }
        return GetCodesListData.Subject.builder()
                .id(code.getSubject().getId())
                .name(code.getSubject().getName())
                .build();
    }
}
