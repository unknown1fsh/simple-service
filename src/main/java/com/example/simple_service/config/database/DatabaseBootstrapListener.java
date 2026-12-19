package com.example.simple_service.config.database;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationEnvironmentPreparedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.env.ConfigurableEnvironment;

import java.util.Arrays;
import java.util.List;

public final class DatabaseBootstrapListener
        implements ApplicationListener<ApplicationEnvironmentPreparedEvent> {

    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseBootstrapListener.class);
    private static final List<String> EXTERNAL_DATABASE_PROFILES = List.of("postgresql", "mysql");

    private final DatabaseProvisioner provisioner;

    public DatabaseBootstrapListener() {
        this(new DatabaseProvisioner(new JdbcDatabaseAdminFactory()));
    }

    DatabaseBootstrapListener(DatabaseProvisioner provisioner) {
        this.provisioner = provisioner;
    }

    @Override
    public void onApplicationEvent(ApplicationEnvironmentPreparedEvent event) {
        ConfigurableEnvironment environment = event.getEnvironment();
        List<String> activeExternalProfiles = Arrays.stream(environment.getActiveProfiles())
                .filter(EXTERNAL_DATABASE_PROFILES::contains)
                .toList();

        if (activeExternalProfiles.isEmpty()) {
            return;
        }
        if (activeExternalProfiles.size() > 1) {
            throw new IllegalStateException("Only one external database profile can be active");
        }

        String profile = activeExternalProfiles.get(0);
        String jdbcUrl = environment.getRequiredProperty("spring.datasource.url");
        String username = environment.getRequiredProperty("spring.datasource.username");
        String password = environment.getRequiredProperty("spring.datasource.password");

        provisioner.ensureDatabaseExists(profile, jdbcUrl, username, password);
        LOGGER.info("Database '{}' is available for the '{}' profile",
                DatabaseTarget.from(DatabaseVendor.fromProfile(profile).orElseThrow(), jdbcUrl).databaseName(),
                profile);
    }
}
