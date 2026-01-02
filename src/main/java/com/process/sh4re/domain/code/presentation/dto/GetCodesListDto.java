package com.process.sh4re.domain.code.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.vo.CodeVo;
import lombok.Builder;

import java.util.List;

public class GetCodesListDto {
    public record Request(
            Long subjectId,
            Long authorId,
            String sort
    ) {
        public GetCodesListData.Command toCommand(Actor actor) {
            return GetCodesListData.Command.builder()
                    .actor(actor)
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
