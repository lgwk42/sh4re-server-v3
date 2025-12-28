package com.process.sh4re.domain.auth.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import com.process.sh4re.global.dto.ApiResponse;
import com.process.sh4re.global.dto.ErrorResponse;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.global.statuscode.StatusCode;
import com.process.sh4re.global.exception.ApplicationException;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        // 만약 토큰이 없어서 에러가 발생했다면 응답을 설정하고 return
        if (isEmptyJwtThenSetResponse(request, response)) return;

        // 반환 타입 설정
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        // body 생성
        Throwable exception = authException.getCause() != null ? authException.getCause() : authException;
        ErrorResponse body = getBody(exception);

        // response에 생성한 body를 직렬화하여 저장한다.
//        objectMapper.writeValue(response.getOutputStream(), ApiResponse.error(body, HttpStatus.UNAUTHORIZED));
    }

    private static ErrorResponse getBody(Throwable exception) {
        HttpStatusCode statusCode;
        if (exception instanceof ApplicationException) {
//            statusCode = ((ApplicationException) exception).getHttpStatusCode();
        } else if (
                exception instanceof JwtException ||
                        exception instanceof BadCredentialsException ||
                        exception instanceof IllegalArgumentException
        ) {
//            statusCode = AuthStatusCode.INVALID_JWT.getHttpStatus();
        } else {
//            statusCode = AuthStatusCode.AUTHENTICATION_FAILED.getHttpStatus();
        }

//        ApplicationException ex = new ApplicationException(statusCode, exception);
//        return ErrorResponse.of(
//                statusCode.toString(),
//                ex.getMessage() == null ? statusCode.toString() : ex.getMessage()
//        );
        return null;
    }

    private boolean isEmptyJwtThenSetResponse(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String token = jwtTokenProvider.getJwtFromRequest(request);
        if (!StringUtils.hasText(token)) {
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            ErrorResponse body = ErrorResponse.of(
//                    AuthStatusCode.LOGIN_REQUIRED.getCode(),
//                    AuthStatusCode.LOGIN_REQUIRED.getMessage());
//            objectMapper.writeValue(response.getOutputStream(), ApiResponse.error(body, HttpStatus.UNAUTHORIZED));
            return true;
        }
        return false;
    }
}
