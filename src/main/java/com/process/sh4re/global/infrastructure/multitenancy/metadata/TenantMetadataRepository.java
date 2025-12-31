package com.process.sh4re.global.infrastructure.multitenancy.metadata;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class TenantMetadataRepository {

  private final JdbcTemplate jdbcTemplate;
  private final TenantMetadataRowMapper rowMapper = new TenantMetadataRowMapper();

  public TenantMetadataRepository(
      @Lazy
      @Qualifier("mainJdbcTemplate") JdbcTemplate jdbcTemplate
  ) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public Optional<TenantMetadata> findByTenantId(String tenantId) {
    String sql = """
            SELECT *
            FROM tenant_metadata
            WHERE tenant_id = ?
        """;

    return jdbcTemplate.query(sql, rowMapper, tenantId)
        .stream()
        .findFirst();
  }

  public List<TenantMetadata> findAll() {
    String sql = """
            SELECT *
            FROM tenant_metadata
        """;

    return jdbcTemplate.query(sql, rowMapper);
  }
}
