package com.example.simple_service.config.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

final class JdbcDatabaseAdminFactory implements DatabaseAdminFactory {

    @Override
    public DatabaseAdmin connect(DatabaseTarget target, String username, String password) throws SQLException {
        Connection connection = DriverManager.getConnection(target.adminUrl(), username, password);
        return new JdbcDatabaseAdmin(connection, target.vendor());
    }

    private static final class JdbcDatabaseAdmin implements DatabaseAdmin {

        private final Connection connection;
        private final DatabaseVendor vendor;

        private JdbcDatabaseAdmin(Connection connection, DatabaseVendor vendor) {
            this.connection = connection;
            this.vendor = vendor;
        }

        @Override
        public boolean exists(String databaseName) throws SQLException {
            String sql = switch (vendor) {
                case POSTGRESQL -> "SELECT 1 FROM pg_database WHERE datname = ?";
                case MYSQL -> "SELECT 1 FROM information_schema.schemata WHERE schema_name = ?";
            };

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, databaseName);
                try (var resultSet = statement.executeQuery()) {
                    return resultSet.next();
                }
            }
        }

        @Override
        public void create(String databaseName) throws SQLException {
            String quotedName = switch (vendor) {
                case POSTGRESQL -> '"' + databaseName + '"';
                case MYSQL -> '`' + databaseName + '`';
            };
            String sql = switch (vendor) {
                case POSTGRESQL -> "CREATE DATABASE " + quotedName;
                case MYSQL -> "CREATE DATABASE IF NOT EXISTS " + quotedName;
            };

            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate(sql);
            } catch (SQLException exception) {
                if (vendor != DatabaseVendor.POSTGRESQL || !"42P04".equals(exception.getSQLState())) {
                    throw exception;
                }
            }
        }

        @Override
        public void close() throws SQLException {
            connection.close();
        }
    }
}
