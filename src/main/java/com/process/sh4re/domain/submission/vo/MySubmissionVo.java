package com.process.sh4re.domain.submission.vo;

import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.CodePiecesVo;
import com.process.sh4re.domain.assignment.vo.CodePileVo;
import lombok.Builder;

@Builder
public record MySubmissionVo(
        CodePileVo codePileVo,
        CodePiecesVo codePieces,
        AttachedFilesVo attachedFiles
) {}

