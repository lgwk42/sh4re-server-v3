package com.process.sh4re.global.infrastructure.multitenancy.context;

import com.process.sh4re.global.infrastructure.multitenancy.resolver.TenantResolver;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@RequiredArgsConstructor
public class TenantContextFilter extends OncePerRequestFilter {

  private final TenantResolver tenantResolver;

  @Override
  protected void doFilterInternal(
      HttpServletRequest request,
      HttpServletResponse response,
      FilterChain filterChain
  ) throws ServletException, IOException {

    try {
      String tenantIdHeader = request.getHeader("X-Tenant-ID");
      if(request.getRequestURI().contains("/api/auth") && !request.getRequestURI().equals("/api/auth/logout")) {
        if (tenantIdHeader == null || tenantIdHeader.isBlank()) {
          throw new IllegalStateException("헤더에 X-Tenant-ID가 설정되지 않음.");
        }
        TenantContext.set(tenantIdHeader);
      } else {
        String token = request.getHeader("Authorization");
        if(token != null && token.startsWith("Bearer ")) {
          String tenantId = tenantResolver.resolve(request);
          if (tenantId == null || tenantId.isBlank() || !tenantId.equals(tenantIdHeader)) {
            throw new IllegalStateException("tenantId가 설정되지 않았거나 올바르지 않음.");
          }
          TenantContext.set(tenantId);
        }
      }
      filterChain.doFilter(request, response);
    } finally {
      TenantContext.clear();
    }
  }
}
