package com.process.sh4re.global.tenant;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TenantUtil {
    @Value("${spring.datasource.main.url}")
    private String mainDbUrl;

    @Value("${spring.datasource.main.username}")
    private String mainDbUsername;

    @Value("${spring.datasource.main.password}")
    private String mainDbPassword;

    public List<TenantConnectionInfo> loadTenants() throws SQLException {
        Connection conn = DriverManager.getConnection(mainDbUrl, mainDbUsername, mainDbPassword);
        ResultSet rs = conn.createStatement().executeQuery("SELECT sch_tenant_id, sch_db_url, sch_db_username, sch_db_password FROM schools");

        List<TenantConnectionInfo> tenants = new ArrayList<>();
        while (rs.next()) {
            tenants.add(new TenantConnectionInfo(
                    rs.getString("sch_tenant_id"),
                    rs.getString("sch_db_url"),
                    rs.getString("sch_db_username"),
                    rs.getString("sch_db_password")
            ));
        }
        return tenants;
    }
}
