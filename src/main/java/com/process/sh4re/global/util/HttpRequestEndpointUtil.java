package com.process.sh4re.global.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.process.sh4re.domain.common.dto.ErrorResponse;
import com.process.sh4re.domain.common.statuscode.CommonStatusCode;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.DispatcherServlet;
import com.process.sh4re.domain.auth.infrastructure.security.SecurityPathConfig;
import com.process.sh4re.domain.auth.infrastructure.security.SecurityPathConfig.EndpointConfig;

@Slf4j
@Component
@RequiredArgsConstructor
public class HttpRequestEndpointUtil {
    private final ObjectMapper objectMapper;
    private final DispatcherServlet servlet;

    public boolean isInvalidEndpointThenSetResponse(HttpServletRequest request, HttpServletResponse response) {
        if (isEndpointExist(request)) return false;
        try {
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            ErrorResponse body = ErrorResponse.of(CommonStatusCode.ENDPOINT_NOT_FOUND);
            objectMapper.writeValue(response.getOutputStream(), body);
        } catch (IOException e) {
            log.warn("Failed to write invalid endpoint response", e);
        }
        return true;
    }

    public boolean isEndpointExist(HttpServletRequest request) {

        // 1. 실제 요청만 검사 (ERROR, ASYNC 등 제외)
        if (request.getDispatcherType() != DispatcherType.REQUEST) {
            return true; // 보안 로직 스킵
        }

        // 2. 실제 요청 URI 추출
        String requestUri = request.getRequestURI();
        String method = request.getMethod();

        EndpointConfig[] endpointConfigs = SecurityPathConfig.endpointConfigs;

        for (EndpointConfig config : endpointConfigs) {
            PathPatternRequestMatcher matcher;

            if (config.getMethod() != null) {
                matcher = PathPatternRequestMatcher
                    .withDefaults()
                    .matcher(config.getMethod(), config.getPattern());
            } else {
                matcher = PathPatternRequestMatcher
                    .withDefaults()
                    .matcher(config.getPattern());
            }

            if (matcher.matches(request)) {
                return true;
            }
        }

        return false;
    }
}
