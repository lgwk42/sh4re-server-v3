package com.process.sh4re.domain.ai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.ai.domain.Message;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OpenAIRequest {
    @NotBlank(message = "공백을 입력할 수 없습니다.")
    private String model;
    @NotNull(message = "메세지는 필수 입력값입니다.")
    private List<Message> messages;

    @JsonProperty("max_tokens")
    private Integer maxTokens;

    @NotNull(message = "온도는 필수 입력값입니다.")
    private Double temperature;
}