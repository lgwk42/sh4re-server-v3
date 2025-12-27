package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.CreateAssignmentData;
import com.process.sh4re.domain.assignment.presentation.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.presentation.vo.TestCasesVo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.Date;
import java.util.List;

public class CreateAssignmentDto {
    public record Request(
            @JsonProperty("subject_id")
            @NotNull(message = "과목 ID는 필수입니다.")
            Long subjectId,
            @NotBlank(message = "과제 제목은 필수입니다.")
            String title,
            @NotBlank(message = "과제 설명은 필수입니다.")
            String description,
            @Valid
            @JsonProperty("attached_files")
            List<AttachedFilesVo> attachedFiles,
            @Valid
            @JsonProperty("test_cases")
            TestCasesVo testCases,
            @NotNull(message = "마감일은 필수입니다.")
            Date deadline,
            @JsonProperty("unit_id")
            @NotNull(message = "단원 ID는 필수입니다.")
            Long unitId
    ) {
        public CreateAssignmentData.Command toCommand() {
            return CreateAssignmentData.Command.builder()
                    .subjectId(subjectId)
                    .title(title)
                    .description(description)
                    .attachedFiles(attachedFiles)
                    .testCases(testCases)
                    .deadline(deadline)
                    .unitId(unitId)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            @JsonProperty("subject_id")
            Long subjectId,
            String title,
            String description,
            @JsonProperty("attached_files")
            List<AttachedFilesVo> attachedFiles,
            @JsonProperty("test_cases")
            TestCasesVo testCases,
            Date deadline,
            @JsonProperty("unit_id")
            Long unitId
    ) {
    }
}
