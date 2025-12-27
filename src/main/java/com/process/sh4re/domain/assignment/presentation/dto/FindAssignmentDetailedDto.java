package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.presentation.vo.AttachedFiles;
import com.process.sh4re.domain.assignment.presentation.vo.MySubmission;
import com.process.sh4re.domain.assignment.presentation.vo.TestCases;
import lombok.Builder;

import java.util.Date;

public class FindAssignmentDetailedDto {
    @Builder
    public record Response(
            Long id,
            @JsonProperty("subject_id")
            Long subjectId,
            @JsonProperty("unit_id")
            Long unitId,
            String title,
            String description,
            @JsonProperty("attached_files")
            AttachedFiles attachedFiles,
            @JsonProperty("test_cases")
            TestCases testCases,
            @JsonProperty("my_submission")
            MySubmission mySubmission,
            Date deadline,
            String status
    ) {
    }
}
