package com.process.sh4re.domain.assignment.presentation.dto.legacy;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.CodePileVo;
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
