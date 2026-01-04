package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.UserAssignment;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.CodePiecesVo;
import com.process.sh4re.domain.assignment.vo.CodePileVo;
import com.process.sh4re.domain.assignment.vo.MySubmissionVo;
import org.springframework.stereotype.Component;

@Component
public class MySubmissionVoMapper {
    public static MySubmissionVo toVo(UserAssignment userAssignment) {
        if (userAssignment == null) return null;

        // CodePile → CodePileVo (UserAssignment에서 직접 가져옴)
        CodePileVo codePileVo = userAssignment.getCodePile();

        // CodePiecesVo.Vo 변환
        CodePiecesVo.Vo codePiecesVo = userAssignment.getCodePieces();

        // AttachedFilesVo.Vo 변환
        AttachedFilesVo.Vo attachedFilesVo = userAssignment.getAttachedFiles();

        return MySubmissionVo.builder()
                .codePile(codePileVo)
                .codePieces(codePiecesVo)
                .attachedFiles(attachedFilesVo)
                .build();
    }
}