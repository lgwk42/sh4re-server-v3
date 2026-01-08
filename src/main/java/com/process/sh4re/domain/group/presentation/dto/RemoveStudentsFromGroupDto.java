package com.process.sh4re.domain.group.presentation.dto;

import java.util.List;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.group.application.data.RemoveStudentsFromGroupData;

import jakarta.validation.constraints.NotEmpty;

public class RemoveStudentsFromGroupDto {
    public record Request(
            @NotEmpty(message = "학생 ID 목록은 비어있을 수 없습니다.")
            List<Long> studentIds
    ) {
        public RemoveStudentsFromGroupData.Command toCommand(Actor actor) {
            return new RemoveStudentsFromGroupData.Command(actor, studentIds);
        }
    }

    public record Response(
            Long groupId,
            int removedCount
    ) {
        public static Response from(RemoveStudentsFromGroupData.Result result) {
            return new Response(result.groupId(), result.removedCount());
        }
    }
}
