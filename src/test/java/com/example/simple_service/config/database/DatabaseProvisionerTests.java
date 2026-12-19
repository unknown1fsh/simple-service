package com.example.simple_service.config.database;

import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DatabaseProvisionerTests {

    @Test
    void createsMissingPostgresqlDatabaseUsingMaintenanceDatabase() {
        var factory = new FakeDatabaseAdminFactory();
        var provisioner = new DatabaseProvisioner(factory);

        provisioner.ensureDatabaseExists(
                "postgresql",
                "jdbc:postgresql://localhost:5432/simple_service_db?ssl=false",
                "postgres",
                "secret"
        );

        assertThat(factory.connectedTarget.databaseName()).isEqualTo("simple_service_db");
        assertThat(factory.connectedTarget.adminUrl())
                .isEqualTo("jdbc:postgresql://localhost:5432/postgres?ssl=false");
        assertThat(factory.databases).contains("simple_service_db");
    }

    @Test
    void createsMissingMysqlDatabaseUsingServerConnection() {
        var factory = new FakeDatabaseAdminFactory();
        var provisioner = new DatabaseProvisioner(factory);

        provisioner.ensureDatabaseExists(
                "mysql",
                "jdbc:mysql://localhost:3306/simple_service?useSSL=false&serverTimezone=UTC",
                "root",
                "secret"
        );

        assertThat(factory.connectedTarget.databaseName()).isEqualTo("simple_service");
        assertThat(factory.connectedTarget.adminUrl())
                .isEqualTo("jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC");
        assertThat(factory.databases).contains("simple_service");
    }

    @Test
    void leavesExistingDatabaseUnchanged() {
        var factory = new FakeDatabaseAdminFactory();
        factory.databases.add("simple_service_db");
        var provisioner = new DatabaseProvisioner(factory);

        provisioner.ensureDatabaseExists(
                "postgresql",
                "jdbc:postgresql://localhost:5432/simple_service_db",
                "postgres",
                "secret"
        );

        assertThat(factory.createCount).isZero();
    }

    @Test
    void skipsExternalProvisioningForH2() {
        var factory = new FakeDatabaseAdminFactory();
        var provisioner = new DatabaseProvisioner(factory);

        provisioner.ensureDatabaseExists(
                "h2",
                "jdbc:h2:mem:simple_service",
                "sa",
                ""
        );

        assertThat(factory.connectedTarget).isNull();
    }

    @Test
    void rejectsUnsafeDatabaseNames() {
        var provisioner = new DatabaseProvisioner(new FakeDatabaseAdminFactory());

        assertThatThrownBy(() -> provisioner.ensureDatabaseExists(
                "postgresql",
                "jdbc:postgresql://localhost:5432/simple-service;DROP DATABASE postgres",
                "postgres",
                "secret"
        )).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("database name");
    }

    private static final class FakeDatabaseAdminFactory implements DatabaseAdminFactory {

        private final Set<String> databases = new HashSet<>();
        private DatabaseTarget connectedTarget;
        private int createCount;

        @Override
        public DatabaseAdmin connect(DatabaseTarget target, String username, String password) {
            connectedTarget = target;
            return new DatabaseAdmin() {
                @Override
                public boolean exists(String databaseName) {
                    return databases.contains(databaseName);
                }

                @Override
                public void create(String databaseName) {
                    databases.add(databaseName);
                    createCount++;
                }

                @Override
                public void close() throws SQLException {
                    // No external resource in this in-memory test double.
                }
            };
        }
    }
}
