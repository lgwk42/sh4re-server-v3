package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.vo.CodeVo;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class GetCodesListDto {
    public record Request(
            @JsonProperty("subject_id")
            Long subjectId,
            @JsonProperty("author_id")
            Long authorId,
            String sort
    ) {
        public GetCodesListData.GetCodesListCommand toCommand() {
            return GetCodesListData.GetCodesListCommand.builder()
                    .subjectId(subjectId)
                    .authorId(authorId)
                    .sort(sort)
                    .build();
        }
    }

    @Builder
    public record Response(
            List<CodeVo> codes
    ) {
    }
}
