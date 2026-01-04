package com.process.sh4re.global.infrastructure.multitenancy.config;

import com.process.sh4re.global.infrastructure.multitenancy.datasource.TenantRoutingDataSource;
import com.process.sh4re.global.infrastructure.multitenancy.registry.TenantDataSourceRegistry;
import java.util.HashMap;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class DataSourceConfig {

  @Bean
  @Primary
  public DataSource dataSource(
      @Qualifier("mainDataSource") DataSource mainDataSource,
      TenantDataSourceRegistry registry
  ) {
    TenantRoutingDataSource ds = new TenantRoutingDataSource(registry);
    ds.setDefaultTargetDataSource(mainDataSource);
    Map <Object,Object> targets = new HashMap<>();
    targets.put("__DEFAULT__", mainDataSource);
    ds.setTargetDataSources(targets);
    ds.afterPropertiesSet();
    return ds;
  }
}
