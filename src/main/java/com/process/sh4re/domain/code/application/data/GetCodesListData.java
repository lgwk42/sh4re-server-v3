package com.process.sh4re.domain.code.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.domain.enums.LanguageType;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class GetCodesListData {
    @Builder
    public record Command(
            Actor actor,
            Long subjectId,
            Long authorId,
            String sort,
            Long lastCodeId
    ) {
    }

    @Builder
    public record Result(
            List<Code> codes,
            Boolean hasNext,
            Long lastId
    ) {
    }

    @Builder
    public record Code(
            Long id,
            String title,
            String description,
            Author author,
            LanguageType language,
            String code,
            Integer likeCount,
            Subject subject,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
    }

    @Builder
    public record Author(
            Long id,
            String name,
            String profileUrl
    ) {
    }

    @Builder
    public record Subject(
            Long id,
            String name
    ) {
    }
}
