package com.process.sh4re.domain.auth.infrastructure.security.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.process.sh4re.domain.common.dto.ErrorResponse;
import com.process.sh4re.domain.common.exception.ApplicationException;
import com.process.sh4re.domain.exception.mapper.HttpStatusMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@RequiredArgsConstructor
@Component
public class SecurityExceptionHandler extends OncePerRequestFilter {

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws ServletException, IOException {
    try {
      chain.doFilter(request, response);
    } catch (ApplicationException ex) {
      //응답 정보 설정
      setResponse(response, ex);
    }
  }

  private void setResponse(HttpServletResponse response, ApplicationException ex) throws RuntimeException, IOException {
    ErrorResponse errorResponse = ErrorResponse.builder()
        .timestamp(LocalDateTime.now())
        .code(ex.getStatusCode().getCode())
        .message(ex.getMessage())
        .build();
    ObjectMapper objectMapper = new ObjectMapper();
    objectMapper.registerModule(new JavaTimeModule());
    String jsonResponse = objectMapper.writeValueAsString(errorResponse);

    response.setStatus(HttpStatusMapper.toHttpStatus(ex.getStatusCode()).value());
    response.setContentType("application/json;charset=UTF-8");
    response.getWriter().print(jsonResponse);
  }
}