package com.process.sh4re.domain.assignment.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record CodePieces(
        @JsonProperty("code_pieces")
        @NotNull(message = "코드 조각들은 값이 있어야합니다.")
        List<CodePiece> codePieces
) {
}
