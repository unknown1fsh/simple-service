package com.example.simple_service.config.database;

import java.util.regex.Pattern;

record DatabaseTarget(DatabaseVendor vendor, String adminUrl, String databaseName) {

    private static final Pattern SAFE_DATABASE_NAME = Pattern.compile("[A-Za-z0-9_]+");

    static DatabaseTarget from(DatabaseVendor vendor, String jdbcUrl) {
        String protocol = switch (vendor) {
            case POSTGRESQL -> "jdbc:postgresql://";
            case MYSQL -> "jdbc:mysql://";
        };

        if (jdbcUrl == null || !jdbcUrl.startsWith(protocol)) {
            throw new IllegalArgumentException("JDBC URL does not match the active database profile");
        }

        int databasePathStart = jdbcUrl.indexOf('/', protocol.length());
        if (databasePathStart < 0) {
            throw new IllegalArgumentException("JDBC URL must include a database name");
        }

        int queryStart = jdbcUrl.indexOf('?', databasePathStart);
        int databasePathEnd = queryStart >= 0 ? queryStart : jdbcUrl.length();
        String databaseName = jdbcUrl.substring(databasePathStart + 1, databasePathEnd);
        if (!SAFE_DATABASE_NAME.matcher(databaseName).matches()) {
            throw new IllegalArgumentException("JDBC URL contains an unsafe database name");
        }

        String query = queryStart >= 0 ? jdbcUrl.substring(queryStart) : "";
        String adminDatabase = vendor == DatabaseVendor.POSTGRESQL ? "postgres" : "";
        String adminUrl = jdbcUrl.substring(0, databasePathStart + 1) + adminDatabase + query;

        return new DatabaseTarget(vendor, adminUrl, databaseName);
    }
}
