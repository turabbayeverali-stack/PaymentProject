package org.example.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConfig {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/payment";
        String user = "postgres";
        String password = "rud123";
        return DriverManager.getConnection(url,user,password);

    }

}
