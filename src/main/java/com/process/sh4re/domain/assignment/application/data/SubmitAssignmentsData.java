package com.process.sh4re.domain.assignment.application.data;

import com.process.sh4re.domain.assignment.presentation.vo.AttachedFiles;
import com.process.sh4re.domain.assignment.presentation.vo.CodePieces;
import com.process.sh4re.domain.assignment.presentation.vo.CodePile;
import lombok.Builder;

import java.util.List;

public class SubmitAssignmentsData {
    @Builder
    public record Command(
            CodePile codePile,
            List<CodePieces> codePieces,
            List<AttachedFiles> attachedFiles
    ) {
    }

    @Builder
    public record Result(
            Long id
    ) {
    }
}
