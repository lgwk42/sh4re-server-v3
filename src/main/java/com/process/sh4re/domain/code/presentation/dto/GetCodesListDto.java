package com.process.sh4re.domain.code.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.domain.enums.SortType;
import com.process.sh4re.domain.code.exception.InvalidSortTypeException;
import com.process.sh4re.domain.code.vo.CodeVo;
import lombok.Builder;

import java.util.List;

public class GetCodesListDto {
    public record Request(
            Long subjectId,
            Long authorId,
            String sort,
            Long lastCodeId
    ) {
        public GetCodesListData.Command toCommand(Actor actor) {
            // Validate sort type
            SortType sortType;
            try {
                sortType = SortType.from(sort);
            } catch (IllegalArgumentException e) {
                throw new InvalidSortTypeException();
            }
            
            return GetCodesListData.Command.builder()
                    .actor(actor)
                    .subjectId(subjectId)
                    .authorId(authorId)
                    .sort(sortType.getValue())
                    .lastCodeId(lastCodeId)
                    .build();
        }
    }

    @Builder
    public record Response(
            List<CodeVo> codes,
            Boolean hasNext,
            Long lastId
    ) {
    }
}
