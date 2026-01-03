package com.process.sh4re.domain.assignment.vo;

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
        CodePiecesVo.Response codePieces,
        @JsonProperty("attached_files")
        @Valid
        AttachedFilesVo.Response attachedFiles
) {
}
