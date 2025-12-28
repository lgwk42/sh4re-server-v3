package com.process.sh4re.global.config;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.sql.DataSource;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import com.process.sh4re.global.tenant.SchoolRoutingDataSource;
import com.process.sh4re.global.tenant.TenantConnectionInfo;
import com.process.sh4re.global.tenant.TenantUtil;

@Configuration
@EnableJpaRepositories(
        basePackages = {
            "com.process.sh4re.domain.notice.repository",
                "com.process.sh4re.domain.assignment.repository",
                "com.process.sh4re.domain.classplacement.repository",
                "com.process.sh4re.domain.code.repository",
                "com.process.sh4re.domain.handout.repository",
                "com.process.sh4re.domain.subject.repository",
                "com.process.sh4re.domain.unit.repository"
        },
        entityManagerFactoryRef = "tenantEntityManagerFactory",
        transactionManagerRef = "tenantTransactionManager"
)
@RequiredArgsConstructor
public class TenantDBConfig {
    private final TenantUtil tenantUtil;

    @Bean
    @DependsOn("mainEntityManagerFactory")
    public DataSource tenantDataSource() throws SQLException {
        SchoolRoutingDataSource routingDataSource = new SchoolRoutingDataSource();

        Map<Object, Object> targetDataSources = new HashMap<>();
        List<TenantConnectionInfo> tenants = tenantUtil.loadTenants(); // school1, school2, ...

        for (TenantConnectionInfo tenantInfo : tenants) {
            targetDataSources.put(tenantInfo.getTenantId(), buildDs(tenantInfo.getDbUrl(), tenantInfo.getDbUsername(), tenantInfo.getDbPassword()));
        }

        routingDataSource.setTargetDataSources(targetDataSources);
        return routingDataSource;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean tenantEntityManagerFactory(
            @Qualifier("tenantDataSource") DataSource ds) {
        return createEntityManagerFactory(ds,
            "com.process.sh4re.domain.notice.domain",
            "com.process.sh4re.domain.assignment.domain",
            "com.process.sh4re.domain.classplacement.domain",
            "com.process.sh4re.domain.code.domain",
            "com.process.sh4re.domain.handout.domain",
            "com.process.sh4re.domain.subject.domain",
            "com.process.sh4re.domain.unit.domain"
        );
    }

    @Bean
    public PlatformTransactionManager tenantTransactionManager(
            @Qualifier("tenantEntityManagerFactory") EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }

    private DataSource buildDs(String url, String username, String password) {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(url);
        ds.setUsername(username);
        ds.setPassword(password);
        return ds;
    }

    private LocalContainerEntityManagerFactoryBean createEntityManagerFactory(DataSource ds, String ...pkgs) {
        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
        emf.setDataSource(ds);
        emf.setPackagesToScan(pkgs);
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        emf.setJpaPropertyMap(Map.of(
                "hibernate.physical_naming_strategy", "org.hibernate.boot.model.naming.CamelCaseToUnderscoresNamingStrategy"
        ));

        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        emf.setJpaProperties(props);

        return emf;
    }
}
