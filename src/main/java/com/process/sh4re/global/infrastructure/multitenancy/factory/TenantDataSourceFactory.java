package com.process.sh4re.global.infrastructure.multitenancy.factory;

import javax.sql.DataSource;

public interface TenantDataSourceFactory {
  DataSource create(String tenantId);
}
