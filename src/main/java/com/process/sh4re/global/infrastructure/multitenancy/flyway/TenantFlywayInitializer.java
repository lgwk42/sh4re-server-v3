package com.process.sh4re.global.infrastructure.multitenancy.flyway;

import com.process.sh4re.global.infrastructure.multitenancy.metadata.TenantMetadataRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TenantFlywayInitializer implements ApplicationListener<ApplicationReadyEvent> {

  private final TenantFlywayService flywayService;
  private final TenantMetadataRepository repository;

  @Override
  public void onApplicationEvent(@NonNull ApplicationReadyEvent event) {
    repository.findAll().forEach(t -> flywayService.migrate(t.tenantId()));
  }
}
