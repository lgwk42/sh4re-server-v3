package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.CodePiece;
import com.process.sh4re.domain.assignment.vo.CodePiecesVo;

import java.util.List;

public class CodePiecesVoMapper {
    public static CodePiecesVo.Vo toVo(List<CodePiece> codePieces) {
        List<CodePiecesVo.CodePiece> pieces = codePieces.stream()
                .map(cp -> CodePiecesVo.CodePiece.builder()
                        .title(cp.getTitle())
                        .content(cp.getContent())
                        .language(cp.getLanguage())
                        .build())
                .toList();

        return CodePiecesVo.Vo.builder()
                .codePieces(pieces)
                .build();
    }
}
