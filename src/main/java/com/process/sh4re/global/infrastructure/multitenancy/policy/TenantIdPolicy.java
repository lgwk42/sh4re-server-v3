package com.process.sh4re.global.infrastructure.multitenancy.policy;

import com.process.sh4re.domain.auth.exception.notfound.IncorrectTenantIdException;
import com.process.sh4re.global.infrastructure.multitenancy.metadata.TenantMetadataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TenantIdPolicy {

  private final TenantMetadataRepository repository;

  public void check(String tenantId) {
    if(tenantId == null || tenantId.isEmpty()) throw new BadCredentialsException("Invalid Tenant ID", new IncorrectTenantIdException());
    repository.findByTenantId(tenantId).orElseThrow(() -> new BadCredentialsException("Invalid Tenant ID", new IncorrectTenantIdException()));
  }
}
