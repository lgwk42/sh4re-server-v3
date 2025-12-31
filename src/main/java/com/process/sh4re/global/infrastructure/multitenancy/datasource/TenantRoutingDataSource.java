package com.process.sh4re.global.infrastructure.multitenancy.datasource;

import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContext;
import java.util.Map;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

public class TenantRoutingDataSource extends AbstractRoutingDataSource {
  @Override
  protected Object determineCurrentLookupKey() {
    String tenantId = TenantContext.get();
    if(tenantId == null) {
      return "__DEFAULT__";
    }
    return tenantId;
  }
}
