package com.process.sh4re.domain.auth.infrastructure.security.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.process.sh4re.domain.auth.exception.notfound.IncorrectTenantIdException;
import com.process.sh4re.domain.auth.exception.unauthorized.JwtAuthenticationException;
import com.process.sh4re.domain.auth.exception.unauthorized.TokenEmptyException;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.common.dto.ErrorResponse;
import com.process.sh4re.domain.exception.exception.ApplicationException;
import com.process.sh4re.global.util.HttpRequestEndpointUtil;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import com.process.sh4re.domain.common.statuscode.StatusCode;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;
    private final JwtUtil jwtUtil;
    private final HttpRequestEndpointUtil httpRequestEndpointUtil;

    // jwt 인증 실패 시 클라이언트에 보낼 에러 응답을 만듬
    @Override
    public void commence(
        HttpServletRequest request,
        HttpServletResponse response,
        AuthenticationException authException
    ) throws IOException {
        if (httpRequestEndpointUtil.isInvalidEndpointThenSetResponse(request, response)) {
            return;
        }

        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        if(authException.getCause() instanceof IncorrectTenantIdException ex) {
            objectMapper.writeValue(
                    response.getOutputStream(),
                    ErrorResponse.of(ex.getStatusCode())
            );
        }
        if (authException instanceof JwtAuthenticationException jwtEx) {
            objectMapper.writeValue(
                response.getOutputStream(),
                ErrorResponse.of(jwtEx.getStatusCode())
            );
            return;
        }

        objectMapper.writeValue(
            response.getOutputStream(),
            ErrorResponse.of(AuthStatusCode.AUTHENTICATION_FAILED)
        );
    }


    private static ErrorResponse getBody(Throwable exception) {
        StatusCode statusCode = null;
        if (exception instanceof ApplicationException) {
            statusCode = ((ApplicationException) exception).getStatusCode();
        } else if (
            exception instanceof JwtException ||
                exception instanceof BadCredentialsException ||
                exception instanceof IllegalArgumentException
        ) {
            statusCode = AuthStatusCode.INVALID_JWT;
        } else if (exception instanceof JwtAuthenticationException jwtEx) {
            return ErrorResponse.of(jwtEx.getStatusCode());
        } else {
            statusCode = AuthStatusCode.AUTHENTICATION_FAILED;
        }

        return ErrorResponse.of(statusCode);
    }
}
