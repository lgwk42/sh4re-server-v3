package com.process.sh4re.domain.assignment.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.util.List;

public class CodePiecesVo {
        @Builder
        public record CodePiece(
                @NotBlank(message = "코드 제목은 필수입니다.")
                String title,

                @NotBlank(message = "코드 내용은 필수입니다.")
                String content,

                @NotBlank(message = "코드 언어는 필수입니다.")
                String language
        ) {
        }

        @Builder
        public record Response(
                @JsonProperty("code_pieces")
                @NotEmpty(message = "코드 조각 목록은 비어 있을 수 없습니다.")
                List<CodePiece> codePieces
        ) {
        }
}
