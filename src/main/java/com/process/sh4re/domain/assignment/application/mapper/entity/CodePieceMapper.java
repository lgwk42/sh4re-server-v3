package com.process.sh4re.domain.assignment.application.mapper.entity;

import com.process.sh4re.domain.assignment.domain.entity.CodePiece;
import com.process.sh4re.domain.assignment.domain.entity.MySubmission;
import com.process.sh4re.domain.assignment.vo.CodePiecesVo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CodePieceMapper {
    // CodePiecesVo.Vo -> MySubmission의 codePieces 리스트 생성
    public static List<CodePiece> toEntityList(CodePiecesVo.Vo vo, MySubmission submission) {
        return vo.codePieces().stream()
                .map(cp -> toEntity(cp, submission))
                .collect(Collectors.toList());
    }

    // CodePiecesVo.CodePiece -> CodePiece 엔티티
    public static CodePiece toEntity(CodePiecesVo.CodePiece cpVo, MySubmission submission) {
        CodePiece entity = new CodePiece();
        entity.setTitle(cpVo.title());
        entity.setContent(cpVo.content());
        entity.setLanguage(cpVo.language());
        entity.setSubmission(submission); // 연관 설정
        return entity;
    }
}
