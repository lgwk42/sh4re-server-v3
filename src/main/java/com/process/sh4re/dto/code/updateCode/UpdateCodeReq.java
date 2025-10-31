package com.process.sh4re.dto.code.updateCode;

import jakarta.validation.constraints.NotBlank;
import com.process.sh4re.domain.code.domain.Code;

public record UpdateCodeReq(
    @NotBlank String title,
    @NotBlank String language,
    String description,
    @NotBlank String code
) {
  public Code toEntity(Code existingCode) {
    existingCode.setTitle(title);
    existingCode.setLanguage(language);
    existingCode.setDescription(description);
    existingCode.setCode(code);
    return existingCode;
  }
}