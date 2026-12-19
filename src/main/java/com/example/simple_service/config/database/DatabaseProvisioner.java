package com.example.simple_service.config.database;

import java.sql.SQLException;

final class DatabaseProvisioner {

    private final DatabaseAdminFactory adminFactory;

    DatabaseProvisioner(DatabaseAdminFactory adminFactory) {
        this.adminFactory = adminFactory;
    }

    void ensureDatabaseExists(String profile, String jdbcUrl, String username, String password) {
        DatabaseVendor vendor = DatabaseVendor.fromProfile(profile).orElse(null);
        if (vendor == null) {
            return;
        }

        DatabaseTarget target = DatabaseTarget.from(vendor, jdbcUrl);
        try (DatabaseAdmin admin = adminFactory.connect(target, username, password)) {
            if (!admin.exists(target.databaseName())) {
                admin.create(target.databaseName());
            }
        } catch (SQLException exception) {
            throw new IllegalStateException(
                    "Could not ensure database '" + target.databaseName()
                            + "' exists. Verify server access, credentials, and CREATE DATABASE permission.",
                    exception
            );
        }
    }
}
