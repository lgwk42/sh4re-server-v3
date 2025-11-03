package com.process.sh4re.domain.code.dto;

import java.time.format.DateTimeFormatter;
import java.util.List;

import com.process.sh4re.domain.code.domain.Code;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.auth.domain.User;

public record GetAllCodesResponse(
        List<CodeDto> codes,
        PageInfo pageInfo
) {
    public static GetAllCodesResponse from(List<CodeWithDetails> codeDetails, PageInfo pageInfo) {
        return new GetAllCodesResponse(codeDetails.stream().map(CodeDto::from).toList(), pageInfo);
    }

    public record PageInfo(
            int currentPage,
            int totalPages,
            long totalElements,
            int size,
            boolean hasNext,
            boolean hasPrevious
    ) {
    }

    public record CodeWithDetails(
            Code code,
            Long likeCount,
            User author,
            ClassPlacement classInfo
    ) {
    }
}

record CodeDto(
        Long id,
        String title,
        User author,
        ClassPlacement classInfo,
        String language,
        String code,
        Long likeCount,
        String assignmentTitle,
        String createdAt,
        String updatedAt
) {
    public static CodeDto from(GetAllCodesResponse.CodeWithDetails details) {
        Code code = details.code();
        String assignmentTitle = code.getAssignment() != null
                ? code.getAssignment().getTitle()
                : "";

        return new CodeDto(
                code.getId(),
                code.getTitle(),
                details.author(),
                details.classInfo(),
                code.getLanguage(),
                code.getCode(),
                details.likeCount(),
                assignmentTitle,
                code.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                code.getUpdatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }
}