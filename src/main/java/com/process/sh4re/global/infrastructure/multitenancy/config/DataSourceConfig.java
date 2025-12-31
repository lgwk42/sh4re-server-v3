package com.process.sh4re.global.infrastructure.multitenancy.config;

import com.process.sh4re.global.infrastructure.multitenancy.datasource.TenantRoutingDataSource;
import com.process.sh4re.global.infrastructure.multitenancy.registry.TenantDataSourceRegistry;
import java.util.Map;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@RequiredArgsConstructor
public class DataSourceConfig {

  private final TenantDataSourceRegistry registry;

  @Bean
  @Primary
  public DataSource dataSource(
      @Qualifier("mainDataSource") DataSource mainDataSource
  ) {
    TenantRoutingDataSource routingDataSource = new TenantRoutingDataSource();
    Map<Object, Object> targets = registry.getAllForRouting();
    targets.put("__DEFAULT__", mainDataSource);
    routingDataSource.setDefaultTargetDataSource(mainDataSource);
    routingDataSource.setTargetDataSources(targets);
    routingDataSource.afterPropertiesSet();
    return routingDataSource;
  }
}
