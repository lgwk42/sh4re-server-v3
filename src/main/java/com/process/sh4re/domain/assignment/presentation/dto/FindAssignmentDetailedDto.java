package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.presentation.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.presentation.vo.MySubmissionVo;
import com.process.sh4re.domain.assignment.presentation.vo.TestCasesVo;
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
            AttachedFilesVo attachedFiles,
            @JsonProperty("test_cases")
            TestCasesVo testCases,
            @JsonProperty("my_submission")
            MySubmissionVo mySubmission,
            Date deadline,
            String status
    ) {
    }
}
