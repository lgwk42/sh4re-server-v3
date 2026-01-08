package com.process.sh4re.domain.assignment.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record UnitAssignmentVo(
        @JsonProperty("unit_assignment")
        UnitAssignmentResponseVo unitAssignment
) {
    public record UnitAssignmentResponseVo(
            @JsonProperty("unit_id")
            Long unitId,

            @JsonProperty("unit_title")
            String unitTitle,

            @JsonProperty("order_index")
            Integer orderIndex,

            @JsonProperty("group_assignments")
            List<GroupAssignmentVo> groupAssignments
    ) {}

    public record GroupAssignmentVo(
            Long id,

            @JsonProperty("subject_id")
            Long subjectId,

            @JsonProperty("unit_id")
            Long unitId,

            String title,
            String description,
            LocalDateTime deadline,

            @JsonProperty("created_at")
            LocalDateTime createdAt
    ) {}
}