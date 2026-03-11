package com.process.sh4re.domain.auth.presentation.mapper;

import com.process.sh4re.domain.auth.application.data.SignInResult;
import com.process.sh4re.domain.auth.presentation.dto.SignInResponse;
import org.springframework.stereotype.Component;

@Component
public class SignInDtoMapper {
    public static SignInResponse toResponse(SignInResult result) {
        return SignInResponse.builder()
                .id(result.id())
                .username(result.username())
                .email(result.email())
                .name(result.name())
                .role(result.role().name())
                .theme(result.theme().name())
                .build();
    }
}
