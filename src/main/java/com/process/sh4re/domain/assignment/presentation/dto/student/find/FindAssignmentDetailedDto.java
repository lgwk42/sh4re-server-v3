package com.process.sh4re.domain.assignment.presentation.dto.student.find;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.MySubmissionVo;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import lombok.Builder;

import java.time.LocalDateTime;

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
            @JsonProperty("test_cases")
            TestCasesVo.Vo testCases,
            @JsonProperty("my_submission")
            MySubmissionVo mySubmission,
            LocalDateTime deadline,
            String status,
            @JsonProperty("author_name")
            String authorName,
            @JsonProperty("attached_files")
            AttachedFilesVo.Vo attachedFiles
    ) {
    }
}
