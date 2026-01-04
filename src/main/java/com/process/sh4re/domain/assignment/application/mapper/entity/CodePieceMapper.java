package com.process.sh4re.domain.assignment.application.mapper.entity;

import com.process.sh4re.domain.assignment.domain.entity.CodePiece;
import com.process.sh4re.domain.assignment.domain.entity.UserAssignment;
import com.process.sh4re.domain.assignment.vo.CodePiecesVo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CodePieceMapper {
    // CodePiecesVo.Vo -> UserAssignment의 codePieces 리스트 생성
    public static List<CodePiece> toEntityList(CodePiecesVo.Vo vo, UserAssignment userAssignment) {
        return vo.codePieces().stream()
                .map(cp -> toEntity(cp, userAssignment))
                .collect(Collectors.toList());
    }

    // CodePiecesVo.CodePiece -> CodePiece 엔티티
    public static CodePiece toEntity(CodePiecesVo.CodePiece cpVo, UserAssignment userAssignment) {
        CodePiece entity = new CodePiece();
        entity.setTitle(cpVo.title());
        entity.setContent(cpVo.content());
        entity.setLanguage(cpVo.language());
        entity.setUserAssignment(userAssignment); // 연관 설정
        return entity;
    }
}