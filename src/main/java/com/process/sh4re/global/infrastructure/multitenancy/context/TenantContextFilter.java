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
      if(request.getRequestURI().equals("/auth/signup")){
        String tenantId = request.getHeader("X-Tenant-ID");
        TenantContext.set(tenantId);
      } else {
        String token = request.getHeader("Authorization");
        if(token != null && token.startsWith("Bearer ")) {
          String tenantId = tenantResolver.resolve(request);
          if (tenantId == null || tenantId.isBlank()) {
            throw new IllegalStateException("tenantId가 설정되지 않음.");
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
