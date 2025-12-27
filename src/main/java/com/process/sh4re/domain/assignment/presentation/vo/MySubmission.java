package com.process.sh4re.domain.assignment.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import lombok.Builder;

@Builder
public record MySubmission(
        @JsonProperty("code_pile")
        @Valid
        CodePile codePile,
        @JsonProperty("code_pieces")
        @Valid
        CodePieces codePieces,
        @JsonProperty("attached_files")
        @Valid
        AttachedFiles attachedFiles
) {
}
