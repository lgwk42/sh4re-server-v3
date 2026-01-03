package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.MySubmission;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.CodePiecesVo;
import com.process.sh4re.domain.assignment.vo.CodePileVo;
import com.process.sh4re.domain.assignment.vo.MySubmissionVo;
import org.springframework.stereotype.Component;

@Component
public class MySubmissionVoMapper {
    public static MySubmissionVo toVo(MySubmission submission) {
        if (submission == null) return null;

        // CodePile → CodePileVo
        CodePileVo codePileVo = submission.getCodePile() != null
                ? CodePileVo.builder()
                .files(submission.getCodePile().getFiles())
                .folders(submission.getCodePile().getFolders())
                .build()
                : null;

        // CodePiecesVo.Vo 변환
        CodePiecesVo.Vo codePiecesVo = CodePiecesVoMapper.toVo(submission.getCodePieces());

        // AttachedFilesVo.Vo 변환
        AttachedFilesVo.Vo attachedFilesVo = AttachedFilesVoMapper.toVo(submission.getAttachedFiles());

        return MySubmissionVo.builder()
                .codePile(codePileVo)
                .codePieces(codePiecesVo)
                .attachedFiles(attachedFilesVo)
                .build();
    }
}
