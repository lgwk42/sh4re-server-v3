package com.process.sh4re.domain.auth.presentation.mapper;

import com.process.sh4re.domain.auth.application.data.SignInData;
import com.process.sh4re.domain.auth.presentation.dto.SignInDto;
import org.springframework.stereotype.Component;

@Component
public class SignInDtoMapper {
    public static SignInDto.Response toResponse(SignInData.Result result) {
        return SignInDto.Response.builder()
                .id(result.id())
                .username(result.username())
                .email(result.email())
                .name(result.name())
                .role(result.role().name())
                .theme(result.theme().name())
                .build();
    }
}
