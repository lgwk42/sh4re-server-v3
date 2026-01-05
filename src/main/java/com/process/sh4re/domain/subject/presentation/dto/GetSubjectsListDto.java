package com.process.sh4re.domain.subject.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.vo.SubjectVo;
import lombok.Builder;

import java.util.List;

public class GetSubjectsListDto {
    public record Request(
            Integer year
    ) {
        public GetSubjectsListData.Command toCommand(Actor actor) {
            return new GetSubjectsListData.Command(actor, year);
        }
    }

    @Builder
    public record Response(
            List<SubjectVo> subjects
    ) {
    }
}
