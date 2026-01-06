package com.process.sh4re.global.infrastructure.multitenancy.policy;

import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContext;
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
public class TenantValidationFilter extends OncePerRequestFilter {

  private final TenantIdPolicy tenantIdPolicy;

  @Override
  protected void doFilterInternal(
      HttpServletRequest request,
      HttpServletResponse response,
      FilterChain filterChain
  ) throws ServletException, IOException {
    String path = request.getRequestURI();
    if (path.startsWith("/swagger-ui") || path.startsWith("/api-docs")) {
      filterChain.doFilter(request, response);
      return;
    }

    String tenantId = TenantContext.get();

    tenantIdPolicy.check(tenantId);

    filterChain.doFilter(request, response);
  }
}
