package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.FixAssignmentData;
import com.process.sh4re.domain.assignment.presentation.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.presentation.vo.TestCasesVo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

public class FixAssignmentDto {
    public record Request(
            @NotNull(message = "과제 제목은 필수입니다.")
            String title,
            @NotNull(message = "과제 설명은 필수입니다.")
            String description,
            @JsonProperty("unit_id")
            @NotNull(message = "단원 ID는 필수입니다.")
            Long unitId,
            @Valid
            @JsonProperty("attached_files")
            @NotNull(message = "첨부 파일 정보는 필수입니다.")
            List<AttachedFilesVo> attachedFiles,
            @Valid
            @JsonProperty("test_cases")
            @NotNull(message = "테스트케이스 정보는 필수입니다.")
            TestCasesVo testCases
    ) {
        public FixAssignmentData.Command toCommand() {
            return FixAssignmentData.Command.builder()
                    .title(title)
                    .description(description)
                    .unitId(unitId)
                    .attachedFiles(attachedFiles)
                    .testCases(testCases)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String title,
            String description,
            @JsonProperty("unit_id")
            Long unitId,
            @JsonProperty("attached_files")
            List<AttachedFilesVo> attachedFiles,
            @JsonProperty("test_cases")
            TestCasesVo testCases
    ) {
    }
}
