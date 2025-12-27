package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.SubmitAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.vo.AttachedFiles;
import com.process.sh4re.domain.assignment.presentation.vo.CodePieces;
import com.process.sh4re.domain.assignment.presentation.vo.CodePile;
import jakarta.validation.Valid;
import lombok.Builder;

import java.util.List;

public class SubmitAssignmentsDto {
    public record Request(
            @Valid
            @JsonProperty("code_pile")
            CodePile codePile,
            @Valid
            @JsonProperty("code_pieces")
            List<CodePieces> codePieces,
            @Valid
            @JsonProperty("attached_files")
            List<AttachedFiles> attachedFiles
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
