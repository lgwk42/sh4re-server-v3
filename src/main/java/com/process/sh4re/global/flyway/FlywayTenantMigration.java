package com.process.sh4re.global.flyway;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.flywaydb.core.Flyway;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import com.process.sh4re.global.tenant.TenantUtil;
import com.process.sh4re.global.tenant.TenantConnectionInfo;

@Slf4j
@Component
@RequiredArgsConstructor
public class FlywayTenantMigration implements ApplicationRunner {
    private final TenantUtil tenantUtil;

    @Override
    public void run(ApplicationArguments args) throws SQLException {
        List<TenantConnectionInfo> tenants = tenantUtil.loadTenants(); // school1, school2, ...
        for (TenantConnectionInfo tenant : tenants) {
            Flyway flyway = Flyway.configure()
                    .dataSource(tenant.getDbUrl(), tenant.getDbUsername(), tenant.getDbPassword())
                    .locations("classpath:db/migration/tenant")
                    .load();

            if (hasPendingMigrations(flyway)) {
                log.info("Migrating tenant: {}", tenant.getTenantId());
                flyway.migrate();
            }
        }
    }

    private boolean hasPendingMigrations(Flyway flyway) {
        return Arrays.stream(flyway.info().pending())
                .findAny()
                .isPresent();
    }
}