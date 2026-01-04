package com.process.sh4re.global.infrastructure.multitenancy.factory;

import com.process.sh4re.global.infrastructure.multitenancy.metadata.TenantMetadata;
import com.process.sh4re.global.infrastructure.multitenancy.metadata.TenantMetadataRepository;
import com.process.sh4re.domain.auth.infrastructure.security.crypto.CryptoService;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DefaultTenantDataSourceFactory
    implements TenantDataSourceFactory {

  private final TenantMetadataRepository metadataRepository;
  private final CryptoService cryptoService;

  @Override
  public DataSource create(String tenantId) {
    TenantMetadata meta = metadataRepository.findByTenantId(tenantId)
        .orElseThrow();

    HikariConfig config = new HikariConfig();
    String dbUrl = String.format(
        "jdbc:postgresql://%s:%d/%s",
        meta.dbHost(),
        meta.dbPort(),
        meta.dbName()
    );
    config.setJdbcUrl(dbUrl);
    config.setUsername(meta.dbUsername());
    config.setPassword(cryptoService.decrypt(meta.dbPasswordEnc()));
    config.setDriverClassName("org.postgresql.Driver");

    config.setMaximumPoolSize(5);
    config.setPoolName("tenant-" + tenantId);

    return new HikariDataSource(config);
  }
}
