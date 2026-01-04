package com.process.sh4re.global.infrastructure.multitenancy.policy;

import com.process.sh4re.domain.auth.exception.notfound.TenantIdNotFoundException;
import com.process.sh4re.global.infrastructure.multitenancy.metadata.TenantMetadataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TenantIdPolicy {

  private final TenantMetadataRepository repository;

  public void check(String tenantId) {
    if(tenantId == null || tenantId.isEmpty()) throw new TenantIdNotFoundException();
    repository.findByTenantId(tenantId).orElseThrow(TenantIdNotFoundException::new);
  }
}
