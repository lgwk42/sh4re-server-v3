package com.process.sh4re.global.infrastructure.multitenancy.datasource;

import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContext;
import com.process.sh4re.global.infrastructure.multitenancy.registry.TenantDataSourceRegistry;
import java.util.Map;
import javax.sql.DataSource;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

@RequiredArgsConstructor
public class TenantRoutingDataSource extends AbstractRoutingDataSource {

  private final TenantDataSourceRegistry registry;

  @Override
  protected Object determineCurrentLookupKey() {
    String tenantId = TenantContext.get();
    if(tenantId == null) {
      return "__DEFAULT__";
    }
    return tenantId;
  }

  @Override
  @NonNull
  protected DataSource determineTargetDataSource() {
    String tenantId = (String) determineCurrentLookupKey();
    if (tenantId == null) {
      assert getResolvedDefaultDataSource() != null;
      return getResolvedDefaultDataSource();
    }
    return registry.getOrCreate(tenantId);
  }
}
