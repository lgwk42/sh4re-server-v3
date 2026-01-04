package com.process.sh4re.global.infrastructure.multitenancy.registry;

import com.process.sh4re.global.infrastructure.multitenancy.factory.TenantDataSourceFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.sql.DataSource;
import org.springframework.context.annotation.Lazy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TenantDataSourceRegistry {

  private final TenantDataSourceFactory factory;
  private final Map<String, DataSource> dataSources = new ConcurrentHashMap<>();

  public DataSource getOrCreate(String tenantId) {
    return dataSources.computeIfAbsent(tenantId, factory::create);
  }

  public Map<Object, Object> getAllForRouting() {
    return new HashMap<>(dataSources);
  }
}
