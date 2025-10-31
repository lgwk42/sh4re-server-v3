package com.process.sh4re.domain.ai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.ai.domain.Choice;
import com.process.sh4re.domain.ai.domain.Usage;
import lombok.Data;

import java.util.List;

@Data
public class OpenAIResponse {
    private String id;
    private String object;
    private Long created;
    private String model;
    private List<Choice> choices;
    private Usage usage;
    
    @JsonProperty("system_fingerprint")
    private String systemFingerprint;
}