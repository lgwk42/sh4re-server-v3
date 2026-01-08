package com.process.sh4re.domain.assignment.presentation.dto.teacher.assignment;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.teacher.assignment.FixAssignmentData;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDateTime;

public class FixAssignmentDto {
    public record Request(
            @JsonProperty("subject_id")
            @NotNull(message = "과목 ID는 필수입니다.")
            Long subjectId,

            @NotBlank(message = "과제 제목은 필수입니다.")
            String title,

            @NotBlank(message = "과제 설명은 필수입니다.")
            String description,

            @JsonProperty("input_description")
            @NotBlank(message = "입력 설명은 필수입니다.")
            String inputDescription,

            @JsonProperty("output_description")
            @NotBlank(message = "출력 설명은 필수입니다.")
            String outputDescription,

            @Valid
            @JsonProperty("attached_files")
            AttachedFilesVo attachedFiles,

            @Valid
            @JsonProperty("test_cases")
            TestCasesVo testCases,

            @NotNull(message = "마감일은 필수입니다.")
            LocalDateTime deadline,

            @JsonProperty("unit_id")
            @NotNull(message = "단원 ID는 필수입니다.")
            Long unitId
    ) {
        public FixAssignmentData.Command toCommand(Actor actor, Long id) {
            return FixAssignmentData.Command.builder()
                    .subjectId(subjectId)
                    .title(title)
                    .description(description)
                    .inputDescription(inputDescription)
                    .outputDescription(outputDescription)
                    .attachedFiles(attachedFiles)
                    .testCases(testCases)
                    .deadline(deadline)
                    .unitId(unitId)
                    .actor(actor)
                    .assignmentId(id)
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

            @JsonProperty("input_description")
            String inputDescription,

            @JsonProperty("output_description")
            String outputDescription,

            @JsonProperty("attached_files")
            AttachedFilesVo attachedFiles,

            @JsonProperty("test_cases")
            TestCasesVo testCases,

            LocalDateTime deadline,

            @JsonProperty("unit_id")
            Long unitId
    ) {}
}