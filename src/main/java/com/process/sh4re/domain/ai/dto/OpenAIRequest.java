package com.process.sh4re.domain.ai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.ai.domain.Message;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OpenAIRequest {
    @NotBlank(message = "공백을 입력할 수 없습니다.")
    private String model;
    @NotNull(message = "Null을 입력할 수 없습니다.")
    private List<Message> messages;

    @JsonProperty("max_tokens")
    private Integer maxTokens;

    @NotNull(message = "Null을 입력할 수 없습니다.")
    private Double temperature;
}