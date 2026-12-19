package com.example.simple_service.config.database;

import java.util.Locale;
import java.util.Optional;

enum DatabaseVendor {
    POSTGRESQL,
    MYSQL;

    static Optional<DatabaseVendor> fromProfile(String profile) {
        if (profile == null) {
            return Optional.empty();
        }

        return switch (profile.toLowerCase(Locale.ROOT)) {
            case "postgresql" -> Optional.of(POSTGRESQL);
            case "mysql" -> Optional.of(MYSQL);
            default -> Optional.empty();
        };
    }
}
