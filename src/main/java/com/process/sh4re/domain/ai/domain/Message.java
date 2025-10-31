package com.process.sh4re.domain.ai.domain;

import lombok.Data;

@Data
public class Message {
    private String role;
    private String content;
}