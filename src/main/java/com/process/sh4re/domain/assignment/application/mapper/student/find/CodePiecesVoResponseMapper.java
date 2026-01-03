package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.domain.entity.CodePiece;
import com.process.sh4re.domain.assignment.vo.CodePiecesVo;

import java.util.List;

public class CodePiecesVoResponseMapper {
    public static CodePiecesVo.Response toResponse(List<CodePiece> codePieces) {
        List<CodePiecesVo.CodePiece> pieces = codePieces.stream()
                .map(cp -> CodePiecesVo.CodePiece.builder()
                        .title(cp.getTitle())
                        .content(cp.getContent())
                        .language(cp.getLanguage())
                        .build())
                .toList();

        return CodePiecesVo.Response.builder()
                .codePieces(pieces)
                .build();
    }
}
