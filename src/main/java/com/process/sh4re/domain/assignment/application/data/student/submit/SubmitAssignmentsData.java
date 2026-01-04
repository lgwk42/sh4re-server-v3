package com.process.sh4re.domain.assignment.application.data.student.submit;

import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.CodePiecesVo;
import com.process.sh4re.domain.assignment.vo.CodePileVo;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class SubmitAssignmentsData {
    @Builder
    public record Command(
            CodePileVo codePile,
            CodePiecesVo.Vo codePieces,
            AttachedFilesVo.Vo attachedFiles,
            Actor actor,
            Long id
    ) {
    }

    @Builder
    public record Result(
            Long id
    ) {
    }
}
