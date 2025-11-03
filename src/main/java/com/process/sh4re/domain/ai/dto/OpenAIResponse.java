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
    @NotBlank(message = "아이디는 필수 반환값입니다.")
    private String id;
    @NotBlank(message = "내용은 필수 반환값입니다.")
    private String object;
    @NotNull(message = "생성 정보는 필수 반환값입니다.")
    private Long created;
    @NotBlank(message = "모델 정보는 필수 반환값입니다.")
    private String model;
    @NotNull(message = "선택 정보는 필수 반환값입니다.")
    private List<Choice> choices;
    @NotNull(message = "사용정보는 필수 반환값입니다.")
    private Usage usage;

    @JsonProperty("system_fingerprint")
    private String systemFingerprint;
}