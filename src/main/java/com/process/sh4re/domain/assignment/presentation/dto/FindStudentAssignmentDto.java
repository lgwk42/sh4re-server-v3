package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.presentation.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.presentation.vo.CodePileVo;
import lombok.Builder;

public class FindStudentAssignmentDto {
    @Builder
    public record Response(
            @JsonProperty("code_pile")
            CodePileVo codePile,
            @JsonProperty("attached_files")
            AttachedFilesVo attachedFiles
    ) {
    }
}
