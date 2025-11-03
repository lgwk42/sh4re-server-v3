package com.process.sh4re.domain.code.dto;

import java.time.format.DateTimeFormatter;

import com.process.sh4re.domain.code.domain.Code;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.auth.domain.User;

public record GetCodeResponse(
        Long id,
        String title,
        User author,
        String language,
        String description,
        String code,
        Long likeCount,
        boolean isLikedByUser,
        ClassPlacement classInfo,
        String assignmentTitle,
        String createdAt,
        String updatedAt
) {
    public static GetCodeResponse from(Code code, Long likeCount, boolean isLikedByUser, User author, ClassPlacement classInfo) {
        String assignmentTitle = code.getAssignment() != null
                ? code.getAssignment().getTitle()
                : "";

        return new GetCodeResponse(
                code.getId(),
                code.getTitle(),
                author,
                code.getLanguage(),
                code.getDescription(),
                code.getCode(),
                likeCount,
                isLikedByUser,
                classInfo,
                assignmentTitle,
                code.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                code.getUpdatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }
}