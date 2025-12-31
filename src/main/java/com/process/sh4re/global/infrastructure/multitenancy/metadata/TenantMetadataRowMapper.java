package com.process.sh4re.global.infrastructure.multitenancy.metadata;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class TenantMetadataRowMapper implements RowMapper<TenantMetadata> {

  @Override
  public TenantMetadata mapRow(ResultSet rs, int rowNum) throws SQLException {
    return new TenantMetadata(
        rs.getString("tenant_id"),
        rs.getString("db_host"),
        rs.getInt("db_port"),
        rs.getString("db_name"),
        rs.getString("db_username"),
        rs.getString("db_password_enc"),
        rs.getTimestamp("created_at").toLocalDateTime()
    );
  }
}