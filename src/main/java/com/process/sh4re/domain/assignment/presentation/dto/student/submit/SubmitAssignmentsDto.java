package com.process.sh4re.domain.assignment.presentation.dto.student.submit;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.student.submit.SubmitAssignmentsData;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.CodePiecesVo;
import com.process.sh4re.domain.assignment.vo.CodePileVo;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import jakarta.validation.Valid;
import lombok.Builder;

public class SubmitAssignmentsDto {
    public record Request(
            @Valid
            @JsonProperty("code_pile")
            CodePileVo codePile,
            @Valid
            @JsonProperty("code_pieces")
            CodePiecesVo.Vo codePieces,
            @Valid
            @JsonProperty("attached_files")
            AttachedFilesVo.Vo attachedFiles,
            Actor actor,
            Long id
    ) {
        public SubmitAssignmentsData.Command toCommand(Actor actor, Long id) {
            return SubmitAssignmentsData.Command.builder()
                    .codePile(codePile)
                    .codePieces(codePieces)
                    .attachedFiles(attachedFiles)
                    .actor(actor)
                    .id(id)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id
    ) {
    }
}
