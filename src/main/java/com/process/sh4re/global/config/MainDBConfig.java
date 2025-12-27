package com.process.sh4re.global.config;

import jakarta.persistence.EntityManagerFactory;

import java.util.Map;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = {
                "com.process.sh4re.domain.auth.repository",
                "com.process.sh4re.domain.user.repository",
                "com.process.sh4re.domain.school.repository"
        },
        entityManagerFactoryRef = "mainEntityManagerFactory",
        transactionManagerRef = "mainTransactionManager"
)
public class MainDBConfig {

    @Value("${spring.datasource.main.url}")
    private String mainDBUrl;

    @Value("${spring.datasource.main.username}")
    private String mainDBUsername;

    @Value("${spring.datasource.main.password}")
    private String mainDBPassword;

    @Bean
    public DataSource mainDataSource() {
        return DataSourceBuilder.create()
                .url(mainDBUrl)
                .username(mainDBUsername)
                .password(mainDBPassword)
                .build();
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean mainEntityManagerFactory(
            @Qualifier("mainDataSource") DataSource ds) {
        return createEntityManagerFactory(ds,
            "com.process.sh4re.domain.auth.domain",
            "com.process.sh4re.domain.user.domain",
            "com.process.sh4re.domain.school.domain"
        );
    }

    @Bean
    public PlatformTransactionManager mainTransactionManager(
            @Qualifier("mainEntityManagerFactory") EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }

    private LocalContainerEntityManagerFactoryBean createEntityManagerFactory(DataSource ds, String ...pkgs) {
        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
        emf.setDataSource(ds);
        emf.setPackagesToScan(pkgs);
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        emf.setJpaPropertyMap(Map.of(
                "hibernate.physical_naming_strategy", "org.hibernate.boot.model.naming.CamelCaseToUnderscoresNamingStrategy"
        ));

        return emf;
    }
}
