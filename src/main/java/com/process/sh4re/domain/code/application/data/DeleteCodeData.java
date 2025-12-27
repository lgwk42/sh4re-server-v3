package com.process.sh4re.domain.code.application.data;

import lombok.Builder;

public class DeleteCodeData {

    @Builder
    public record DeleteCodeCommand(
            Long id
    ) {
        public static DeleteCodeData.DeleteCodeCommand from(Long codeId) {
            return new DeleteCodeData.DeleteCodeCommand(codeId);
        }
    }

    @Builder
    public record DeleteCodeResult(
            Long id
    ) {}
}
