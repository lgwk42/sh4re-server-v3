package com.process.sh4re.domain.assignment.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import lombok.Builder;

@Builder
public record MySubmissionVo(
        @JsonProperty("code_pile")
        @Valid
        CodePileVo codePile,
        @JsonProperty("code_pieces")
        @Valid
        CodePiecesVo codePieces,
        @JsonProperty("attached_files")
        @Valid
        AttachedFilesVo attachedFiles
) {
}
