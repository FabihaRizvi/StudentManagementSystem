package com.fabiha.sms.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:h2:file:./database/smsdb";
    private static final String user = "sa";
    private static final String password = "";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, user, password);
    }
}