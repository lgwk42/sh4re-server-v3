package com.process.sh4re.global.infrastructure.multitenancy.resolver;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

@Component
public class JwtTenantResolver implements TenantResolver {

  @Override
  public String resolve(HttpServletRequest request) {
    return (String) request.getAttribute("tenantId");
  }
}
