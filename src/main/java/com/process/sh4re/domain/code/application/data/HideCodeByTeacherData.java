package com.process.sh4re.domain.code.application.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

public class HideCodeByTeacherData {

    @Builder
    public record HideCodeByTeacherCommand(
            Long id,
            Boolean isHidden
    ) {
        public static HideCodeByTeacherCommand from(Long codeId, Boolean isHidden) {
            return new HideCodeByTeacherCommand(codeId, isHidden);
        }
    }

    @Builder
    public record HideCodeByTeacherResult(
            Long id,
            Boolean isHidden
    ) {

    }
}
