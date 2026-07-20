package br.com.usermanager.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionFactory {

    private static final String URL = "jdbc:postgresql://localhost:5432/usermanager";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    private ConnectionFactory() {
    }

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}