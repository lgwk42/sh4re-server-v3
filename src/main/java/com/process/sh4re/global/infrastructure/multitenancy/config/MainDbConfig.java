package com.process.sh4re.global.infrastructure.multitenancy.config;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class MainDbConfig {

  @Bean
  @ConfigurationProperties(prefix = "main.datasource")
  public DataSource mainDataSource() {
    return DataSourceBuilder.create().build();
  }

  @Bean
  public JdbcTemplate mainJdbcTemplate(
      @Qualifier("mainDataSource") DataSource ds) {
    return new JdbcTemplate(ds);
  }
}
