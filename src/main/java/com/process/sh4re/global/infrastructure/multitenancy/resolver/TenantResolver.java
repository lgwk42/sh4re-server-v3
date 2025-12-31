package com.process.sh4re.global.infrastructure.multitenancy.resolver;

import jakarta.servlet.http.HttpServletRequest;

public interface TenantResolver {
  String resolve(HttpServletRequest request);
}
