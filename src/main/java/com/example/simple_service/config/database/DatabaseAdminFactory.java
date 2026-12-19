package com.example.simple_service.config.database;

import java.sql.SQLException;

interface DatabaseAdminFactory {

    DatabaseAdmin connect(DatabaseTarget target, String username, String password) throws SQLException;
}
