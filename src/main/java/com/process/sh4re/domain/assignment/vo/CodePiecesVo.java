package com.process.sh4re.domain.assignment.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.util.List;

@Builder
public record CodePiecesVo(
        @JsonProperty("code_pieces")
        @NotEmpty
        List<CodePieceVo> codePieces
) {
}
