package com.process.sh4re.domain.ai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.ai.domain.Message;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OpenAIRequest {
    private String model;
    private List<Message> messages;
    
    @JsonProperty("max_tokens")
    private Integer maxTokens;
    
    private Double temperature;
}