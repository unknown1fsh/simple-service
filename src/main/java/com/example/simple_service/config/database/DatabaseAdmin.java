package com.example.simple_service.config.database;

import java.sql.SQLException;

interface DatabaseAdmin extends AutoCloseable {

    boolean exists(String databaseName) throws SQLException;

    void create(String databaseName) throws SQLException;

    @Override
    void close() throws SQLException;
}
