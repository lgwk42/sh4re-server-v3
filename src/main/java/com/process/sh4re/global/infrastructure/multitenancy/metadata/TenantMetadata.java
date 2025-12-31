package com.process.sh4re.global.infrastructure.multitenancy.metadata;

import java.time.LocalDateTime;

public record TenantMetadata (
    String tenantId,
    String dbHost,
    Integer dbPort,
    String dbName,
    String dbUsername,
    String dbPasswordEnc,
    LocalDateTime createdAt
) {}
