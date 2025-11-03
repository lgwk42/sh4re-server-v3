package com.process.sh4re.domain.ai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.ai.domain.Choice;
import com.process.sh4re.domain.ai.domain.Usage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OpenAIResponse {
    @NotBlank(message = "공백을 반환할 수 없습니다.")
    private String id;
    @NotBlank(message = "공백을 반환할 수 없습니다.")
    private String object;
    @NotNull(message = "Null을 반환할 수 없습니다.")
    private Long created;
    @NotBlank(message = "공백을 반환할 수 없습니다.")
    private String model;
    @NotNull(message = "Null을 반환할 수 없습니다.")
    private List<Choice> choices;
    @NotNull(message = "Null을 반환할 수 없습니다.")
    private Usage usage;

    @JsonProperty("system_fingerprint")
    private String systemFingerprint;
}