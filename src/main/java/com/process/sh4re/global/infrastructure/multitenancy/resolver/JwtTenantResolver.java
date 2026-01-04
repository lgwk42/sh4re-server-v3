package com.process.sh4re.global.infrastructure.multitenancy.resolver;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

@Component
public class JwtTenantResolver implements TenantResolver {

  @Override
  public String resolve(HttpServletRequest request) {
    String uri = request.getRequestURI();
    if(uri.contains("/api/auth") && !uri.equals("/api/auth/logout")) return request.getHeader("X-Tenant-ID");
    return (String) request.getAttribute("tenantId");
  }
}
