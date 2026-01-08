package com.process.sh4re.domain.group.presentation.dto;

import com.process.sh4re.domain.group.application.data.DeleteGroupData;

public class DeleteGroupDto {
    public record Response(
            Long id,
            boolean hasStudents
    ) {
        public static Response from(DeleteGroupData.Result result) {
            return new Response(result.id(), result.hasStudents());
        }
    }
}
