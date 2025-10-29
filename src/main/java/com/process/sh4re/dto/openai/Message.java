package com.process.sh4re.dto.openai;

import lombok.Data;

@Data
public class Message {
    private String role;
    private String content;
}