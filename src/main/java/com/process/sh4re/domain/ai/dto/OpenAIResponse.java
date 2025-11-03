package com.process.sh4re.domain.ai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.ai.domain.Choice;
import com.process.sh4re.domain.ai.domain.Usage;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OpenAIResponse {
    @NotNull
    private String id;
    @NotNull
    private String object;
    @NotNull
    private Long created;
    @NotNull
    private String model;
    @NotNull
    private List<Choice> choices;
    @NotNull
    private Usage usage;

    @JsonProperty("system_fingerprint")
    private String systemFingerprint;
}