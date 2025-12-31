package com.process.sh4re.domain.assignment.application.data;

import com.process.sh4re.domain.assignment.presentation.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.presentation.vo.CodePiecesVo;
import com.process.sh4re.domain.assignment.presentation.vo.CodePileVo;
import lombok.Builder;

import java.util.List;

public class SubmitAssignmentsData {
    @Builder
    public record Command(
            CodePileVo codePile,
            List<CodePiecesVo> codePieces,
            List<AttachedFilesVo> attachedFiles
    ) {
    }

    @Builder
    public record Result(
            Long id
    ) {
    }
}
