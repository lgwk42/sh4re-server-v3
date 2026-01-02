package com.process.sh4re.domain.auth.infrastructure.security.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.common.dto.ErrorResponse;
import com.process.sh4re.domain.common.exception.ApplicationException;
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
import org.springframework.util.StringUtils;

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
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        // invalid endpoint인 경우 response를 직접 작성하고 종료
        if(httpRequestEndpointUtil.isInvalidEndpointThenSetResponse(request, response)) return;
        // 만약 토큰이 없어서 에러가 발생했다면 응답을 설정하고 return
        if (isEmptyJwtThenSetResponse(request, response)) return;

        // 반환 타입 설정
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        // body 생성
        Throwable exception = authException.getCause() != null ? authException.getCause() : authException;
        ErrorResponse body = getBody(exception);

        // response에 생성한 body를 직렬화하여 저장한다.
        objectMapper.writeValue(response.getOutputStream(), body);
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
        } else {
            statusCode = AuthStatusCode.AUTHENTICATION_FAILED;
        }

        return ErrorResponse.of(statusCode);
    }

    private boolean isEmptyJwtThenSetResponse(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String token = jwtUtil.getJwtFromRequest(request);
        if (!StringUtils.hasText(token)) {
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            ErrorResponse body = ErrorResponse.of(AuthStatusCode.LOGIN_REQUIRED);
            objectMapper.writeValue(response.getOutputStream(), body);
            return true;
        }
        return false;
    }
}
