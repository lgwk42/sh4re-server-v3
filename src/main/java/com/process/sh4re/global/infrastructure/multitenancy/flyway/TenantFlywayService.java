package com.process.sh4re.global.infrastructure.multitenancy.flyway;

import com.process.sh4re.global.infrastructure.multitenancy.factory.TenantDataSourceFactory;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TenantFlywayService {

  private final TenantDataSourceFactory factory;

  public void migrate(String tenantId) {
    DataSource ds = factory.create(tenantId);

    Flyway.configure()
        .dataSource(ds)
        .locations("classpath:db/migration")
        .load()
        .migrate();
  }
}
