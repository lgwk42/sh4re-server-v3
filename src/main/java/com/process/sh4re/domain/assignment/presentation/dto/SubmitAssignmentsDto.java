package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.SubmitAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.presentation.vo.CodePiecesVo;
import com.process.sh4re.domain.assignment.presentation.vo.CodePileVo;
import jakarta.validation.Valid;
import lombok.Builder;

import java.util.List;

public class SubmitAssignmentsDto {
    public record Request(
            @Valid
            @JsonProperty("code_pile")
            CodePileVo codePile,
            @Valid
            @JsonProperty("code_pieces")
            List<CodePiecesVo> codePieces,
            @Valid
            @JsonProperty("attached_files")
            List<AttachedFilesVo> attachedFiles
    ) {
        public SubmitAssignmentsData.Command toCommand() {
            return SubmitAssignmentsData.Command.builder()
                    .codePile(codePile)
                    .codePieces(codePieces)
                    .attachedFiles(attachedFiles)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id
    ) {
    }
}
